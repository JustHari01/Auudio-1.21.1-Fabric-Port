package de.keksuccino.auudio;

import de.keksuccino.auudio.audio.AudioClip;
import de.keksuccino.auudio.audio.external.ExternalSoundResourceLocation;
import net.minecraft.client.sounds.SoundBufferLibrary;
import net.minecraft.server.packs.resources.ResourceProvider;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.TimeUnit;
import static org.junit.jupiter.api.Assertions.*;

class ExternalStreamIntegrationTest {
    @TempDir Path temp;

    @Test void decodesLocalOggThroughMixin() throws Exception {
        byte[] bytes;
        try (var in = getClass().getResourceAsStream("/test-tone.ogg")) {
            assertNotNull(in);
            bytes = in.readAllBytes();
        }
        Path file = temp.resolve("test tone.ogg");
        Files.write(file, bytes);
        var id = new ExternalSoundResourceLocation(file.toString(), AudioClip.SoundType.EXTERNAL_LOCAL).location();
        var library = new SoundBufferLibrary(ResourceProvider.EMPTY);
        try (var stream = library.getStream(id, false).get(15, TimeUnit.SECONDS)) {
            assertEquals(22050, stream.getFormat().getSampleRate());
            assertTrue(stream.read(4096).remaining() > 0);
        }
        var loop = library.getStream(id, true).get(15, TimeUnit.SECONDS);
        try (loop) {
            for (int i = 0; i < 20; i++) {
                assertTrue(loop.read(4096).remaining() > 0, "Loop must continue after end of stream");
            }
        }
    }
    @Test void decodesHttpOggThroughMixin() throws Exception {
        byte[] bytes;
        try (var in = getClass().getResourceAsStream("/test-tone.ogg")) {
            assertNotNull(in);
            bytes = in.readAllBytes();
        }
        var server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/tone.ogg", exchange -> {
            if ("HEAD".equals(exchange.getRequestMethod())) {
                exchange.sendResponseHeaders(200, -1);
            } else {
                exchange.sendResponseHeaders(200, bytes.length);
                try (var out = exchange.getResponseBody()) { out.write(bytes); }
            }
            exchange.close();
        });
        server.start();
        try {
            String url = "http://127.0.0.1:" + server.getAddress().getPort() + "/tone.ogg";
            var id = new ExternalSoundResourceLocation(url, AudioClip.SoundType.EXTERNAL_WEB).location();
            var library = new SoundBufferLibrary(ResourceProvider.EMPTY);
            try (var stream = library.getStream(id, false).get(15, TimeUnit.SECONDS)) {
                assertEquals(22050, stream.getFormat().getSampleRate());
                assertTrue(stream.read(4096).remaining() > 0);
            }
        } finally { server.stop(0); }
    }

}
