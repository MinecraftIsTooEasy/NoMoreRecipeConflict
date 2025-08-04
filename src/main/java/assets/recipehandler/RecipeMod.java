package assets.recipehandler;

import moddedmite.rustedironcore.network.PacketReader;
import net.fabricmc.api.ModInitializer;
import net.xiaoyu233.fml.FishModLoader;

public class RecipeMod implements ModInitializer {
	static final boolean debug = FishModLoader.isDevelopmentEnvironment();

	@Override
	public void onInitialize() {
		RecipeEventHandler.register();
		if (FishModLoader.isServer()) {
			PacketReader.registerServerPacketReader(C2SRecipeConflict.CHANNEL, C2SRecipeConflict::new);
		}
	}
}
