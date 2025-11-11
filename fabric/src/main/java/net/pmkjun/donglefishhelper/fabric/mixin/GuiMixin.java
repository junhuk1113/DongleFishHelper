package net.pmkjun.donglefishhelper.fabric.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.pmkjun.donglefishhelper.FishHelperClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Environment(EnvType.CLIENT)
@Mixin(Gui.class)
public class GuiMixin {

    @Shadow
    private Component title;

    @Shadow
    private Component overlayMessageString;

    private Minecraft minecraft = Minecraft.getInstance();
    FishHelperClient fishhelper = FishHelperClient.getInstance();

    @Inject(method = "render", at = {@At("RETURN")}, cancellable = false)
    private void renderMixin(GuiGraphics guiGraphics, DeltaTracker deltaTracker, CallbackInfo info) {
        if(!minecraft.options.hideGui && fishhelper.isHereDongleLand()) { //F1 눌렀을 때 모드 gui 렌더링 비활성화

            fishhelper.renderEvent(guiGraphics);
        }
    }
}
