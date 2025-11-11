package net.pmkjun.donglefishhelper.mixin;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.network.chat.Component;
import net.pmkjun.donglefishhelper.FishHelperClient;
import net.pmkjun.donglefishhelper.item.FishItemList;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.text.DecimalFormat;
import java.util.List;

@Mixin(ChatComponent.class)
public abstract class ChatMixin {
    private static final int COMMON = 0;
    private static final int UNCOMMON = 1;
    private static final int RARE = 2;
    private static final int EPIC = 3;
    private static final int LEGENDARY = 4;
    private static final int MYTHIC = 5;

    private static final Minecraft mc = Minecraft.getInstance();
    private final FishHelperClient fishhelper = FishHelperClient.getInstance();

    @Inject(at = @At("RETURN"), method = "addMessage(Lnet/minecraft/network/chat/Component;)V")
    private void addMessageMixin(Component message, CallbackInfo ci) {
        if (fishhelper.isHereDongleLand()) {
            String caughtFish;

            //System.out.println(message.toString());

            if ((message.getString().contains("\uE5CD ") && (message.getString().contains("를 잡았습니다!") || message.getString().contains("을 잡았고, 그 길이는"))) ||
                    (message.getString().contains("\uE5CD ") && message.getString().contains("신화의 물에서 낚은") && message.getString().contains("로 변했습니다."))) {
                String fishname ="";
                if(!message.getString().contains("로 변했습니다."))
                    caughtFish = message.toFlatList().get(2).getString();
                else caughtFish = message.toFlatList().get(6).getString();
                FISH:
                {
                    for (String fishName : FishItemList.MYTHIC_FISH_LIST) {
                        if (caughtFish.equals(fishName)) {
                            this.fishhelper.data.fish_Count[MYTHIC]++;
                            this.fishhelper.configManage.save();
                            fishname = fishName;
                            break FISH;
                        }
                    }
                    for (String fishName : FishItemList.LEGENDARY_FISH_LIST) {
                        if (caughtFish.equals(fishName)) {
                            this.fishhelper.data.fish_Count[LEGENDARY]++;
                            this.fishhelper.configManage.save();
                            fishname = fishName;
                            break FISH;
                        }
                    }
                    for (String fishName : FishItemList.EPIC_FISH_LIST) {
                        if (caughtFish.equals(fishName)) {
                            this.fishhelper.data.fish_Count[EPIC]++;
                            this.fishhelper.configManage.save();
                            fishname = fishName;
                            break FISH;
                        }
                    }
                    for (String fishName : FishItemList.RARE_FISH_LIST) {
                        if (caughtFish.equals(fishName)) {
                            this.fishhelper.data.fish_Count[RARE]++;
                            this.fishhelper.configManage.save();
                            fishname = fishName;
                            break FISH;
                        }
                    }
                    for (String fishName : FishItemList.UNCOMMON_FISH_LIST) {
                        if (caughtFish.equals(fishName)) {
                            this.fishhelper.data.fish_Count[UNCOMMON]++;
                            this.fishhelper.configManage.save();
                            fishname = fishName;
                            break FISH;
                        }
                    }
                    for (String fishName : FishItemList.COMMMON_FISH_LIST) {
                        if (caughtFish.equals(fishName)) {
                            this.fishhelper.data.fish_Count[COMMON]++;
                            this.fishhelper.configManage.save();
                            fishname = fishName;
                        }
                    }
                }
                fishhelper.fishCache.addFish(fishname);
            }
            if (message.getString().contains("동글낚시 ➤ 이 배달에 충분한 물고기가 없습니다.")){
                this.fishhelper.deliveryQuests.pushQuestData();
            }
            else if(message.getString().contains("\uE5CD ➤ 배달을 거부했습니다.")){
                this.fishhelper.deliveryQuests.popQuestData();
            }

            if(message.getString().contains("\uE5CD ➤ 낚시 레벨이 ")){
                String level_String;
                int fishing_level;

                level_String = message.getString().replace("\uE5CD ➤ 낚시 레벨이 ", "").replace("로 상승했습니다!", "");

                try{
                    fishing_level = Integer.parseInt(level_String);
                    fishhelper.setFishingLevel(fishing_level);
                    //fishhelper.setFishingLevel(fishing_level);
                    mc.player.displayClientMessage(Component.literal("낚시 레벨 상승 감지! : "+fishing_level), false);

                }
                catch(NumberFormatException e){
                    mc.player.displayClientMessage(Component.literal("낚시 레벨 인식 실패! PMKJun에게 문의하세요"), false);
                }

            }
        }
    }
}