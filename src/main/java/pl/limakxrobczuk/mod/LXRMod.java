package pl.limakxrobczuk.mod;

import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LXRMod implements ModInitializer {
	public static final String MOD_ID = "lxrmod";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info("LXR Mod initialized.");
	}
}