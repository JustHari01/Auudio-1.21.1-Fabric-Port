package de.keksuccino.auudio.audio.external;

import de.keksuccino.auudio.audio.AudioClip;
import net.minecraft.resources.ResourceLocation;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.concurrent.ConcurrentHashMap;

/** Associates a valid Minecraft sound ID with an external audio path. */
public final class ExternalSoundResourceLocation {
    public record Source(String path, AudioClip.SoundType type) {}
    private static final ConcurrentHashMap<ResourceLocation, Source> SOURCES = new ConcurrentHashMap<>();
    private final ResourceLocation location;

    public ExternalSoundResourceLocation(String path, AudioClip.SoundType type) {
        if (path == null || type == null || type == AudioClip.SoundType.INTERNAL_ASSET)
            throw new IllegalArgumentException("External path and type required");
        try {
            byte[] hash = MessageDigest.getInstance("SHA-256").digest((type.name() + ":" + path).getBytes(StandardCharsets.UTF_8));
            location = ResourceLocation.fromNamespaceAndPath("auudio_external", HexFormat.of().formatHex(hash));
            SOURCES.put(location, new Source(path, type));
        } catch (NoSuchAlgorithmException e) { throw new IllegalStateException(e); }
    }
    public ResourceLocation location() { return location; }
    public static Source lookup(ResourceLocation location) { return SOURCES.get(location); }
}
