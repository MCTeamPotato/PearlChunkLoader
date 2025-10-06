package me.kall.pearlchunkloader;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(PearlChunkLoader.MOD_ID)
public final class PearlChunkLoader {
    public static final String MOD_ID = "pearlchunkloader";
    public static final String MOD_NAME = "PearlChunkLoader";
    public static final Logger LOGGER = LogManager.getLogger(MOD_NAME);

    public PearlChunkLoader(FMLJavaModLoadingContext context) {
    }
}
