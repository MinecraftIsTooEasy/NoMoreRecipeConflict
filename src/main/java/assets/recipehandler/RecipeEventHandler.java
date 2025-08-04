package assets.recipehandler;

import moddedmite.rustedironcore.api.event.Handlers;
import moddedmite.rustedironcore.api.event.listener.ITickListener;
import net.minecraft.*;

public class RecipeEventHandler extends Handlers {
    private static RenderHandler renderHandler = new RenderHandler();

    public static void register() {
        Crafting.register(new RecipeCraftHandler());
        Keybinding.register(new RecipeKeyHandler());
        Tick.register(new ITickListener() {
            @Override
            public void onClientTick(Minecraft client) {
                RecipeKeyHandler.instance.keyDown();
            }

            @Override
            public void onRenderTick(float partialTick) {
                renderHandler.onRenderGui();
            }
        });
    }
}
