package assets.recipehandler.mixin;

import assets.recipehandler.RecipeKeyHandler;
import net.minecraft.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public class MinecraftMixin {

//    @Inject(method = "runTick", at = @At("TAIL"))
//    private void tick(CallbackInfo ci) {
//        RecipeKeyHandler.instance.keyDown(false);
//    }
}
