package net.pmkjun.donglefishhelper.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.*;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.pmkjun.donglefishhelper.FishHelperClient;
import net.pmkjun.donglefishhelper.item.FishItemList;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;

@Mixin(ClientPacketListener.class)
public abstract class ClientPacketListenerMixin {
    private ArrayList<Integer> entityids = new ArrayList<>();

    @Shadow
    private ClientLevel level;

    @Inject(at = @At("TAIL"), method = "handleLogin")
    private void triggerJoinEvent(ClientboundLoginPacket packet, CallbackInfo info) {
        Minecraft mc = Minecraft.getInstance();
        FishHelperClient fishhelper = FishHelperClient.getInstance();
        String ip;
        try{
            ip = mc.getCurrentServer().ip;
            //mc.player.displayClientMessage(Component.literal("정상처리 되었습니다. 현재 서버 주소는 \""+ ip + "\" 입니다"),false);
            System.out.println("정상처리 되었습니다. 현재 서버 주소는 \""+ ip + "\" 입니다");
            fishhelper.updateCurrentIP(ip);
        }
        catch (NullPointerException e){
            //.player.displayClientMessage(Component.literal("정상처리 되지 않았습니다. 서버 주소를 알 수 없습니다."),false);
            fishhelper.updateCurrentIP("null");
        }
    }

    @Inject(method = "handleContainerSetSlot",at = {@At("HEAD")})
    public void handleContainerSetSlot(ClientboundContainerSetSlotPacket packet, CallbackInfo ci){
        Minecraft mc = Minecraft.getInstance();
        FishHelperClient fishhelper = FishHelperClient.getInstance();

        if(packet.getContainerId() == 0 && mc.isSameThread()) {//netty io 실행 시 실행하지 않음
            ItemStack itemStack = packet.getItem();
            try {
                int current_count = mc.player.containerMenu.getSlot(packet.getSlot()).getItem().getCount();

                //System.out.println("Container Set Slot : " + itemStack.getHoverName().getString() + "(" + current_count + ">>" + itemStack.getCount() + ")");
                if (FishItemList.getFishType(itemStack.getHoverName())!=null && itemStack.getComponents().has(DataComponents.CUSTOM_MODEL_DATA)) {
                    if (itemStack.getCount() != current_count){
                        //mc.player.displayClientMessage(Component.literal("물고기 감지 : " + itemStack.getHoverName().getString() + "(" + current_count + ">>" + itemStack.getCount() + ")"), false);
                        System.out.println("물고기 감지 : " + itemStack.getHoverName().getString() + "(" + current_count + ">>" + itemStack.getCount() + ")");
                        fishhelper.fishCache.catchFish(itemStack.getHoverName().getString(), current_count, itemStack.getCount());
                    }


                }
            } catch (Exception ignored) {}
        }
    }

    @Inject(method = "handleSetEntityData(Lnet/minecraft/network/protocol/game/ClientboundSetEntityDataPacket;)V", at = {@At("TAIL")})
    public void handleSetEntityData(ClientboundSetEntityDataPacket clientboundSetEntityDataPacket, CallbackInfo info){
        Minecraft mc = Minecraft.getInstance();
        FishHelperClient fishhelper = FishHelperClient.getInstance();

        int index;
        if(entityids.contains(clientboundSetEntityDataPacket.id()))
        {
            index = entityids.indexOf(clientboundSetEntityDataPacket.id());
            Entity entity = this.level.getEntity(clientboundSetEntityDataPacket.id());
            if(entity instanceof ItemEntity itemEntity){
                try{
                    ItemStack itemStack = itemEntity.getItem();
                    //mc.player.displayClientMessage(Component.literal("item entity added : "+ itemEntity.getItem().getHoverName().getString() + "("+itemEntity.position().distanceToSqr(mc.player.position())+")"),false);
                    //System.out.println("item entity added : "+ itemEntity.getItem().getHoverName().getString() + "("+itemEntity.position().distanceToSqr(mc.player.position())+")");
                    if (FishItemList.getFishType(itemStack.getHoverName())!=null && itemStack.getComponents().has(DataComponents.CUSTOM_MODEL_DATA)) {
                        //System.out.println("item entity added : "+ itemEntity.getItem().getHoverName().getString() + "("+itemEntity.position().distanceToSqr(mc.player.position())+")");
                        if(itemEntity.position().distanceToSqr(mc.player.position())<1.6) {
                            //mc.player.displayClientMessage(Component.literal("물고기 드랍 감지 : " + itemStack.getHoverName().getString() + "(" + itemStack.getCount() + ")"), false);
                            System.out.println("물고기 드랍 감지 : " + itemStack.getHoverName().getString() + "(" + itemStack.getCount() + ")");
                            fishhelper.fishCache.catchFish(itemStack.getHoverName().getString(), itemStack.getCount());
                        }

                    }
                    entityids.remove(index);
                }
                catch(NullPointerException e){
                    //System.out.println("null!");
                    entityids.remove(index);
                }
            }

        }
    }

    @Inject(method = "handleAddEntity(Lnet/minecraft/network/protocol/game/ClientboundAddEntityPacket;)V", at = {@At("RETURN")})
    public void handleAddEntity(ClientboundAddEntityPacket clientboundAddEntityPacket, CallbackInfo info){
        Entity entity = this.level.getEntity(clientboundAddEntityPacket.getId());
        if(entity == null) return;

        if(entity instanceof ItemEntity){
            //System.out.println("item entity added");
            try{
                entityids.add(clientboundAddEntityPacket.getId());
            }
            catch(NullPointerException e){
            }
        }
    }
}