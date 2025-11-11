package net.pmkjun.donglefishhelper.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.world.BossEvent;
import net.pmkjun.donglefishhelper.FishHelperClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;
import java.util.List;

@Mixin(BossEvent.class)
public class bossbarMixin {
    Minecraft mc = Minecraft.getInstance();
    FishHelperClient fishHelperClient = FishHelperClient.getInstance();


    @Shadow
    protected Component name;

    @Inject(method = "setName(Lnet/minecraft/network/chat/Component;)V",at = {@At("RETURN")})
    private void BossBarOverlayMixin(Component bossbarComponent, CallbackInfo cir){
        if(fishHelperClient.isHereDongleLand()) {
            String[] mana;
            String dungeon_level;
            Component text;
            boolean dungeonExp = false;
            boolean isSlot1Updated = false, isSlot3Updated = false, isSlot4Updated = false, isSlot5Updated = false, isHUD = false;
            boolean isSlot1Manarunout = false, isSlot3Manarunout = false, isSlot4Manarunout = false, isSlot5Manarunout = false;

            List<Component> actionbarTextList = bossbarComponent.toFlatList();
            //mc.player.displayClientMessage(Component.literal(bossbarComponent.getStyle().getFont().toString()), false);
            //mc.player.displayClientMessage(Component.literal("보스바 감지"), false);
            for (Component component : actionbarTextList) {
                text = component;

                if (text.getStyle().getFont().getNamespace().equals("mythichud")) {
                    isHUD = true;
                }

                if (text.getStyle().getFont().getPath().equals("layout/top_survival_channel/fonts/region_survival/region")) {
                    fishHelperClient.setCurrentWorld(text.getString());
                } else if (text.getStyle().getFont().getPath().equals("layout/top_survival/fonts/region_survival/region")) {
                    fishHelperClient.setCurrentWorld(text.getString());
                }

            }


        }
    }
}