package assets.recipehandler.mixin;

import assets.recipehandler.C2SRecipeConflict;
import assets.recipehandler.CraftingHandler;
import assets.recipehandler.GuiButtonRecipe;
import moddedmite.rustedironcore.network.Network;
import net.minecraft.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GuiCrafting.class)
public abstract class GuiCraftingMixin extends InventoryEffectRenderer {
    public int recipeIndex;
    private ItemStack oldItem = null;

    public GuiCraftingMixin(Container par1Container) {
        super(par1Container);
    }

    @Inject(method = "drawGuiContainerBackgroundLayer", at = @At("RETURN"))
    protected void drawGuiContainerBackgroundLayer(float par1, int par2, int par3, CallbackInfo ci) {
        this.buttonList.add(new GuiButtonRecipe(243, this.guiLeft, this.guiTop));
    }

    @Override
    protected void actionPerformed(GuiButton par1GuiButton) {
        if (par1GuiButton.id == 243) {
            this.actionPerformed();
        }
    }

    private void actionPerformed() {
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
