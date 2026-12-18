package de.keksuccino.auudio;

import de.keksuccino.auudio.audio.AudioClip;
import de.keksuccino.auudio.audio.AudioClipSound;
import de.keksuccino.auudio.audio.external.ExternalSound;
import de.keksuccino.auudio.audio.external.ExternalSoundResourceLocation;
import net.minecraft.client.resources.sounds.Sound;
import net.minecraft.resources.ResourceLocation;

public final class SoundLocationSmokeTest {
    private static void require(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }
    private static void rejects(Runnable action) {
        try { action.run(); } catch (IllegalArgumentException expected) { return; }
        throw new AssertionError("Expected IllegalArgumentException");
    }
    public static void main(String[] args) {
        net.minecraft.SharedConstants.tryDetectVersion();
        net.minecraft.server.Bootstrap.bootStrap();
        var local = new ExternalSoundResourceLocation("C:/Music/test song.ogg", AudioClip.SoundType.EXTERNAL_LOCAL);
        var same = new ExternalSoundResourceLocation("C:/Music/test song.ogg", AudioClip.SoundType.EXTERNAL_LOCAL);
        var web = new ExternalSoundResourceLocation("C:/Music/test song.ogg", AudioClip.SoundType.EXTERNAL_WEB);
        require(local.location().equals(same.location()), "Stable location");
        require(!local.location().equals(web.location()), "Type separation");
        require(ExternalSoundResourceLocation.lookup(local.location()).path().equals("C:/Music/test song.ogg"), "Path lookup");
        require(ExternalSoundResourceLocation.lookup(web.location()).type() == AudioClip.SoundType.EXTERNAL_WEB, "Type lookup");
        var sound = new ExternalSound(local.location(), 1, 1, 1, Sound.Type.FILE, false, 16);
        require(sound.getPath().equals(local.location()), "External path preserved");
        var internal = ResourceLocation.fromNamespaceAndPath("example", "music/test");
        var internalSound = new AudioClipSound(internal, 1, 1, 1, Sound.Type.FILE, false, false, 16);
        require(internalSound.getPath().equals(ResourceLocation.fromNamespaceAndPath("example", "sounds/music/test.ogg")), "Internal path conversion");
        require(ExternalSoundResourceLocation.lookup(internal) == null, "Unregistered location");
        rejects(() -> new ExternalSoundResourceLocation(null, AudioClip.SoundType.EXTERNAL_LOCAL));
        rejects(() -> new ExternalSoundResourceLocation("x", null));
        rejects(() -> new ExternalSoundResourceLocation("x", AudioClip.SoundType.INTERNAL_ASSET));
        System.out.println("PASS: external and internal sound locations, type separation and validation");
    }
}

