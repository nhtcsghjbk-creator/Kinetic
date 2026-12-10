package dev.orimind.kinetic;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class KineticFirstPerson implements ModInitializer {
    public static final String MOD_ID = "kineticfirstperson";
    public static final Logger LOGGER =
        LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Kinetic First Person loaded.");
    }
}
