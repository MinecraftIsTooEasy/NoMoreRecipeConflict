package assets.recipehandler;

import net.minecraft.Minecraft;
import net.minecraft.EntityClientPlayerMP;
import net.minecraft.ContainerPlayer;
import net.minecraft.ContainerWorkbench;
import net.minecraft.InventoryCrafting;
import net.minecraft.StatCollector;

public class RenderHandler {

	public void onRenderGui() {
		Minecraft mc = Minecraft.getMinecraft();
		if (mc != null && mc.thePlayer != null) {
			EntityClientPlayerMP player = mc.thePlayer;
			if (player.openContainer != null) {
				InventoryCrafting craft = null;
				if (player.openContainer instanceof ContainerPlayer) {
					craft = ((ContainerPlayer) player.openContainer).craft_matrix;
				} else if (player.openContainer instanceof ContainerWorkbench) {
					craft = ((ContainerWorkbench) player.openContainer).craft_matrix;
				}
				if (craft != null) {
					int result = CraftingHandler.getCraftResult(craft, mc.theWorld).size();
					if (result > 1) {
						mc.currentScreen.drawString(mc.fontRenderer, StatCollector.translateToLocal("handler.found.text") + ": " + result, mc.currentScreen.width, mc.currentScreen.height / 2, -1);
					}
				}
			}
		}
	}
}
