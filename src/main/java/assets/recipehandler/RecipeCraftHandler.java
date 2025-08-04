package assets.recipehandler;

import moddedmite.rustedironcore.api.event.events.CraftingRecipeRegisterEvent;
import net.minecraft.Block;
import net.minecraft.Item;
import net.minecraft.ItemStack;

import java.util.function.Consumer;

public class RecipeCraftHandler implements Consumer<CraftingRecipeRegisterEvent> {
    @Override
    public void accept(CraftingRecipeRegisterEvent event) {
        if (RecipeMod.debug) {
            event.registerShapelessRecipe(new ItemStack(Item.appleGold), false, Block.planks, Item.stick);
            event.registerShapelessRecipe(new ItemStack(Item.appleRed), false, Block.planks, Item.stick);
        }
    }
}
