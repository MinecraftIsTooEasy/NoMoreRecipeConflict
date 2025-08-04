package assets.recipehandler;

import java.util.function.Consumer;

import moddedmite.rustedironcore.api.event.listener.IKeybindingListener;
import moddedmite.rustedironcore.network.Network;
import net.minecraft.Minecraft;
import net.minecraft.EntityClientPlayerMP;
import net.minecraft.KeyBinding;
import net.minecraft.ContainerPlayer;
import net.minecraft.ContainerWorkbench;
import net.minecraft.InventoryCrafting;
import net.minecraft.ItemStack;
import org.lwjgl.input.Keyboard;

public class RecipeKeyHandler implements IKeybindingListener {
	public static final String KEY_STRING = "RecipeSwitch";
	public static RecipeKeyHandler instance;
	public int recipeIndex;
	private ItemStack oldItem = null;
	public static KeyBinding recipeKey = new KeyBinding(KEY_STRING, Keyboard.KEY_ADD);

	public RecipeKeyHandler() {
		instance = this;
	}

	public void keyDown() {
		Minecraft mc = Minecraft.getMinecraft();
		if (recipeKey.keyDescription.equals(KEY_STRING) && recipeKey.isPressed()) {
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
						if (recipeIndex == Integer.MAX_VALUE) {
							recipeIndex = 0;
						} else {
							recipeIndex++;
						}
						ItemStack res = CraftingHandler.findMatchingRecipe(craft, mc.theWorld, recipeIndex);
						if (res != null && !ItemStack.areItemStacksEqual(res, oldItem)) {
							Network.sendToServer(new C2SRecipeConflict(oldItem));
							oldItem = res;
						}
					}
				}
			}
		}
	}

	public void onKeybindingRegister(Consumer<KeyBinding> registry) {
		registry.accept(recipeKey);
	}
}
