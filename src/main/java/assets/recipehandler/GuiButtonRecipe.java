package assets.recipehandler;

import moddedmite.rustedironcore.network.Network;
import net.minecraft.*;

public class GuiButtonRecipe extends GuiButton {
    public static int recipeIndex;
    private static ItemStack oldItem = null;

    public GuiButtonRecipe(int par1, int par2, int par3) {
        super(par1, par2, par3, 20, 20, "R");
    }

//    @Override
//    public void mouseReleased(int par1, int par2) {
//        Minecraft mc = Minecraft.getMinecraft();
//        if (mc != null && mc.thePlayer != null) {
//            EntityClientPlayerMP player = mc.thePlayer;
//            if (player.openContainer != null) {
//                InventoryCrafting craft = null;
//                if (player.openContainer instanceof ContainerPlayer) {
//                    craft = ((ContainerPlayer) player.openContainer).craft_matrix;
//                } else if (player.openContainer instanceof ContainerWorkbench) {
//                    craft = ((ContainerWorkbench) player.openContainer).craft_matrix;
//                }
//                if (craft != null) {
//                    if (recipeIndex == Integer.MAX_VALUE) {
//                        recipeIndex = 0;
//                    } else {
//                        recipeIndex++;
//                    }
//                    ItemStack res = CraftingHandler.findMatchingRecipe(craft, mc.theWorld, recipeIndex);
//                    if (res != null && !ItemStack.areItemStacksEqual(res, oldItem)) {
//                        Network.sendToServer(new C2SRecipeConflict(oldItem));
//                        oldItem = res;
//                    }
//                }
//            }
//        }
//    }

    public static void actionPerformed() {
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
                    if (recipeIndex == Integer.MAX_VALUE) {
                        recipeIndex = 0;
                    } else {
                        recipeIndex++;
                    }
                    ItemStack res = CraftingHandler.findMatchingRecipe(craft, mc.theWorld, recipeIndex);
                    if (res != null && !ItemStack.areItemStacksEqual(res, oldItem)) {
                        Network.sendToServer(new C2SRecipeConflict(res));
                        oldItem = res;
                    }
                }
            }
        }
    }
}
