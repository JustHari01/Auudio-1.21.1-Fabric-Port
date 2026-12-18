package de.keksuccino.auudio.mixin.client;

import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.sounds.ChannelAccess;
import net.minecraft.client.sounds.SoundEngine;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

import java.util.Map;

@Mixin(SoundEngine.class)
public interface IMixinSoundEngine {
    @Invoker("calculateVolume") float invokeCalculateVolumeAuudio(SoundInstance instance);

    @Accessor("instanceToChannel") public Map<SoundInstance, ChannelAccess.ChannelHandle> getInstanceToChannelAuudio();

}
