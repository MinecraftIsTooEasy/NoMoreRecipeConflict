package assets.recipehandler;

import moddedmite.rustedironcore.network.Network;
import moddedmite.rustedironcore.network.PacketByteBuf;
import net.minecraft.*;

public class C2SRecipeConflict implements moddedmite.rustedironcore.network.Packet {
	public static final ResourceLocation CHANNEL = new ResourceLocation("nmrc", "RecipeModChanel");
	private ItemStack stack;
//	private EntityPlayer ePlayer;

	public C2SRecipeConflict(ItemStack stack) {
		this.stack = stack;
	}

	public C2SRecipeConflict(PacketByteBuf packetByteBuf) {
		this.stack = packetByteBuf.readItemStack();
	}

	@Override
	public void write(PacketByteBuf packetByteBuf) {
		EntityPlayer ePlayer = Minecraft.getClientPlayer();
		packetByteBuf.writeItemStack(stack);

	}

	@Override
	public void apply(EntityPlayer ePlayer) {
//		this.ePlayer = ePlayer;
		IInventory result = null;
		if (ePlayer.openContainer instanceof ContainerPlayer) {
			result = ((ContainerPlayer) ePlayer.openContainer).craft_result;
		} else if (ePlayer.openContainer instanceof ContainerWorkbench) {
			result = ((ContainerWorkbench) ePlayer.openContainer).craft_result;
		}
		if (result != null) {
			result.setInventorySlotContents(0, stack.copy());
			if (ePlayer instanceof ServerPlayer sPlayer) {
				Network.sendToClient(sPlayer, this);
			}
		}
	}

	@Override
	public ResourceLocation getChannel() {
		return CHANNEL;
	}
}
