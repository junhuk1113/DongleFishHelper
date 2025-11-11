package net.pmkjun.donglefishhelper.fabric.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.pmkjun.donglefishhelper.FishHelperClient;
import net.pmkjun.donglefishhelper.fabric.item.FishItems;
import net.pmkjun.donglefishhelper.util.FishingRod;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import net.pmkjun.donglefishhelper.util.ConvertCooldown;
import net.pmkjun.donglefishhelper.util.ConvertActivateTime;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.function.Function;

@Mixin(ItemModelResolver.class)
public class ItemRendererMixin {
    @Shadow
    private static void fixupSkullProfile(ItemStack stack) {
    }

    @Shadow
    @Final
    private Function<ResourceLocation, ItemModel> modelGetter;

    private final Minecraft mc = Minecraft.getInstance();
    private final FishHelperClient fishhelper = FishHelperClient.getInstance();
    private ItemStack previousMainhandStack;

    @Inject(method = {"appendItemLayers"}, at = {@At("RETURN")})
    public void appendItemLayers(ItemStackRenderState renderState, ItemStack stack, ItemDisplayContext displayContext, Level level, LivingEntity entity, int seed, CallbackInfo ci) {
        if (fishhelper.isHereDongleLand()) {
            Item changed_item;
            List<Component> ItemText;
            String Itemname = null;
            String levelString, rangeString;
            int levelInt, rangeInt;
            double secondDouble;
            long secondLong;

            ItemText = stack.getTooltipLines(Item.TooltipContext.EMPTY, mc.player, TooltipFlag.NORMAL);
            try {
                boolean isActivate;
                if (ItemText.getFirst().getString().contains("신화의 물들")) {
                    if (ItemText.getLast().getString().contains("활성화"))
                        isActivate = true;
                    else
                        isActivate = false;

                    if (isActivate != fishhelper.data.isMythicalWaterActive) {
                        fishhelper.data.isMythicalWaterActive = isActivate;
                        fishhelper.configManage.save();
                        //mc.player.displayClientMessage(Component.literal("신비한 옹달샘 : " + isActivate), false);
                    }
                } else if (ItemText.getFirst().getString().contains("숙련된 낚시꾼")) {
                    if (ItemText.getLast().getString().contains("활성화"))
                        isActivate = true;
                    else
                        isActivate = false;

                    if (isActivate != fishhelper.data.isExpBoosterActive) {
                        fishhelper.data.isExpBoosterActive = isActivate;
                        fishhelper.configManage.save();
                        //mc.player.displayClientMessage(Component.literal("숙련된 낚시꾼 : " + isActivate), false);
                    }
                } else if (ItemText.getFirst().getString().contains("물고기 학교")) {
                    if (ItemText.getLast().getString().contains("활성화"))
                        isActivate = true;
                    else
                        isActivate = false;

                    if (isActivate != fishhelper.data.isOverHotspotActive) {
                        fishhelper.data.isOverHotspotActive = isActivate;
                        fishhelper.configManage.save();
                        //mc.player.displayClientMessage(Component.literal("오버 핫스팟 : " + isActivate), false);
                    }
                } else if (ItemText.getFirst().getString().contains("보물 사냥꾼")) {
                    if (ItemText.getLast().getString().contains("활성화"))
                        isActivate = true;
                    else
                        isActivate = false;

                    if (isActivate != fishhelper.data.isTreasureHunterActive) {
                        fishhelper.data.isTreasureHunterActive = isActivate;
                        fishhelper.configManage.save();
                        //mc.player.displayClientMessage(Component.literal("트레져 헌터 : " + isActivate), false);
                    }
                } else if (ItemText.getFirst().getString().contains("엔트로피 수집가")) {
                    if (ItemText.getLast().getString().contains("활성화"))
                        isActivate = true;
                    else
                        isActivate = false;

                    if (isActivate != fishhelper.data.isEntropyHoarder) {
                        fishhelper.data.isEntropyHoarder = isActivate;
                        fishhelper.configManage.save();
                        //mc.player.displayClientMessage(Component.literal("엔트로피 호더 : " + isActivate), false);
                    }
                }
            }
            catch (NoSuchElementException e){
                //mc.player.displayClientMessage(Component.literal("그런 요소는 읎단다 예외 발생!"),false);
            }

            for (Component text : ItemText) {
                if (Itemname == null)
                    Itemname = text.getString();

                if (!Itemname.equals("활성 시간 업그레이드") && !Itemname.equals("쿨타임 감소 업그레이드")
                        && !Itemname.contains("토템 리더 |") && !Itemname.equals("토템 범위 업그레이드")
                        && !Itemname.contains("콤보 캐쳐 |") && !Itemname.contains("패시브 슬롯 확장")
                        && !Itemname.contains("부족의 외침 |"))
                    break;

                if (text.getString().contains("현재 레벨: ")) {
                    levelString = text.getString().replace("현재 레벨: ", "");
                    levelInt = Integer.parseInt(levelString);
                    //System.out.println(Itemname +" : "+ levelString);

                    if (Itemname.equals("활성 시간 업그레이드")) {
                        if (FishHelperClient.getInstance().data.valueTotemActivetime != ConvertActivateTime.asMinute(levelInt)) {
                            FishHelperClient.getInstance().data.valueTotemActivetime = ConvertActivateTime.asMinute(levelInt);
                            FishHelperClient.getInstance().configManage.save();
                        }
                    }
                    if (Itemname.equals("쿨타임 감소 업그레이드")) {
                        if (FishHelperClient.getInstance().data.valueTotemCooldown != ConvertCooldown.asMinute(levelInt)) {
                            FishHelperClient.getInstance().data.valueTotemCooldown = ConvertCooldown.asMinute(levelInt);
                            FishHelperClient.getInstance().configManage.save();
                        }
                    }
                }
                if (text.getString().contains("현재 범위: ")){
                    if (Itemname.equals("토템 범위 업그레이드")){
                        rangeString = text.getString().replace("현재 범위: ", "");
                        rangeString = rangeString.replace(" 블록", "");

                        rangeInt = Integer.parseInt(rangeString);
                        fishhelper.setTotemRange(rangeInt);
                    }
                }
                if (Itemname.contains("토템 리더 |") && text.getString().contains("효과:")) {
                    levelString = text.getString().replace("➵ 효과: ", "");
                    levelString = levelString.replace(" 감소된 초", "");
                    secondDouble = Double.parseDouble(levelString);
                    secondLong = (long) (secondDouble * 1000);
                    if (FishHelperClient.getInstance().data.valueCooldownReduction != secondLong) {
                        FishHelperClient.getInstance().data.valueCooldownReduction = secondLong;
                        FishHelperClient.getInstance().configManage.save();
                    }
                }

                if (Itemname.contains("콤보 캐쳐 |")) {
                    if(text.getString().contains("최대 콤보:")) {
                        levelString = text.getString().replace("➵ 최대 콤보: ", "");
                        levelString = levelString.replace(".0 콤보", "");
                        levelInt = Integer.parseInt(levelString);
                        //System.out.println(levelString);
                        fishhelper.comboCatcher.setMaxComboCount(levelInt);
                    }
                }

                if(Itemname.contains("부족의 외침 |")){
                    if(text.getString().contains("효과: ")){
                        levelString = text.getString().replace("➵ 효과: ", "").replace("%의 보너스","");
                        if(!levelString.equals(fishhelper.data.shareTotemPercentage)){
                            fishhelper.data.shareTotemPercentage = levelString;
                            fishhelper.configManage.save();
                            //System.out.println("부족의 외침 효과 \""+fishhelper.data.shareTotemPercentage+"\"");
                        }
                    }
                }

                if(Itemname.contains("패시브 슬롯 - 슬롯 증가")){
                    if(text.getString().contains("활성 패시브 슬롯: ")){
                        String slotString;
                        slotString = text.getString().replace("사용중인 패시브 슬롯: (","");
                        slotString = slotString.replace(") 슬롯","");
                        if(!slotString.equals(fishhelper.data.totemSlotString)){
                            fishhelper.data.totemSlotString = slotString;
                            fishhelper.configManage.save();
                            //mc.player.displayClientMessage(Component.literal("토템 슬롯 데이터 저장됨 : " + slotString),false);
                        }
                    }

                }


            }

            ItemStack mainhandStack = mc.player.getMainHandItem();
            if (mainhandStack != previousMainhandStack) {
                previousMainhandStack = mainhandStack;
                //mc.player.sendMessage(Text.literal("MainhandStack 변경됨 : "+mainhandStack.getItem().getTranslationKey()));

                if (mainhandStack.getItem().getDescriptionId().equals("item.minecraft.fishing_rod")) {
                    FishingRod.updateSpec(mainhandStack);
                    fishhelper.setHoldingFishingRod(true);
                }
                else{
                    fishhelper.setHoldingFishingRod(false);
                }
            }

            fixupSkullProfile(stack);
            ResourceLocation resourceLocation = stack.get(DataComponents.ITEM_MODEL);
            if (resourceLocation != null) {
                ItemModel var10000;
                ItemModel extraItemModel = null;

                if (FishItems.getFishItem(stack) != null) {
                    var10000 = modelGetter.apply(new ItemStack(FishItems.getFishItem(stack), stack.getCount()).get(DataComponents.ITEM_MODEL));
                    if(FishItems.getQuestItem(stack, fishhelper) != null){
                        extraItemModel = modelGetter.apply(new ItemStack(FishItems.getQuestItem(stack, fishhelper), stack.getCount()).get(DataComponents.ITEM_MODEL));
                    }
                }

                else if(fishhelper.deliveryQuests.findMatchQuestTooltip(stack.getTooltipLines(Item.TooltipContext.EMPTY, mc.player, TooltipFlag.NORMAL))!=-1){
                    var10000 = modelGetter.apply(new ItemStack(FishItems.getQuestItem(), stack.getCount()).get(DataComponents.ITEM_MODEL));
                }

                else {
                    return;
                }

                ClientLevel var10005;
                if (level instanceof ClientLevel clientLevel) {
                    var10005 = clientLevel;
                } else {
                    var10005 = null;
                }

                var10000.update(renderState, stack, (ItemModelResolver) (Object) this, displayContext, var10005, entity, seed);
                if(extraItemModel != null) {
                    extraItemModel.update(renderState, stack, (ItemModelResolver) (Object) this, displayContext, var10005, entity, seed);
                }
            }
        }
    }
}