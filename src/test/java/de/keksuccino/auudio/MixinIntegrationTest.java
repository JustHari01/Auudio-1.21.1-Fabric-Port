package de.keksuccino.auudio;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.client.sounds.SoundEngine;
import net.minecraft.client.sounds.SoundBufferLibrary;
import net.minecraft.client.sounds.ChannelAccess;
import com.mojang.blaze3d.audio.Channel;
import net.minecraft.client.Minecraft;
import de.keksuccino.auudio.mixin.client.IMixinSoundManager;
import de.keksuccino.auudio.mixin.client.IMixinSoundEngine;
import de.keksuccino.auudio.mixin.client.IMixinChannel;
import de.keksuccino.auudio.mixin.client.IMixinChannelHandle;

class MixinIntegrationTest {
    @Test void clientMixinsApply() {
        assertTrue(IMixinSoundManager.class.isAssignableFrom(SoundManager.class));
        assertTrue(IMixinSoundEngine.class.isAssignableFrom(SoundEngine.class));
        assertTrue(IMixinChannel.class.isAssignableFrom(Channel.class));
        assertTrue(IMixinChannelHandle.class.isAssignableFrom(ChannelAccess.ChannelHandle.class));
        assertNotNull(SoundBufferLibrary.class);
        assertNotNull(Minecraft.class);
    }
}
