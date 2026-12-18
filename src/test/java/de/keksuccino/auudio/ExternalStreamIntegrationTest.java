package de.keksuccino.auudio;

import de.keksuccino.auudio.audio.AudioClip;
import de.keksuccino.auudio.audio.external.ExternalSoundResourceLocation;
import net.minecraft.client.sounds.SoundBufferLibrary;
import net.minecraft.server.packs.resources.ResourceProvider;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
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
            assertTrue(loop.read(4096).remaining() > 0);
        }
    }
}
