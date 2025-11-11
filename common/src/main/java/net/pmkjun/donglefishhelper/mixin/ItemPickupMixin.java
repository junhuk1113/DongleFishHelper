package net.pmkjun.donglefishhelper.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.pmkjun.donglefishhelper.ApiRequestManager;
import net.pmkjun.donglefishhelper.FishHelperClient;
import net.pmkjun.donglefishhelper.util.ShareMode;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractContainerMenu.class)
public class ItemPickupMixin {
	private static final Logger LOGGER = LogManager.getLogger("ItemPickupMixin");
	private final FishHelperClient client = FishHelperClient.getInstance();
	private final Minecraft mc = Minecraft.getInstance();
	@Shadow
	private ItemStack carried;
	@Inject(method = "clicked", at = @At("RETURN"))
	private void onSlotClick(int slotId, int button, ClickType clickType, Player player, CallbackInfo ci) {
		if (player instanceof LocalPlayer && client.isHereDongleLand()) {
			//if (!carried.isEmpty()&&carried.hasTag()) { 수정필요
			if (!carried.isEmpty()) {
				//System.out.println(carried.getTooltipLines(Item.TooltipContext.EMPTY, mc.player, TooltipFlag.NORMAL));
				//System.out.println(carried.getTooltipLines(Item.TooltipContext.EMPTY, mc.player, TooltipFlag.NORMAL).getFirst().getString());
				if(carried.getHoverName().getString().equals("활성화하려면 클릭")){
					LOGGER.info("토템 발동 버튼 눌림");
					client.updateTotemtime();
					//if(client.data.toggleShareTotemDataMode == ShareMode.ON || client.data.toggleShareTotemDataMode == ShareMode.LIMIT) {
						//ApiRequestManager.uploadTotemData();
					//}
				}
				else if(carried.getHoverName().getString().contains("배달 대상") && carried.getHoverName().getString().contains("시작되지 않음") && this.client.data.toggleDeliveryHelper){
					client.deliveryQuests.addLastSelectedQuest(carried.getTooltipLines(Item.TooltipContext.EMPTY, mc.player, TooltipFlag.NORMAL));
				}
				else if(carried.getHoverName().getString().contains("정보:") && carried.getItem().toString().contains("minecraft:knowledge_book")
						&& carried.getTooltipLines(Item.TooltipContext.EMPTY, mc.player, TooltipFlag.NORMAL).get(1).getString().contains("배달은 돈과 엔트로피")){
					client.deliveryQuests.resetQuestData();
				}
			}
		}
	}
}