package net.solarelixir.solaris.world.gen;

public class SolarisWorldGeneration {
    public static void generateModWorldGen() {
        SolarisOreGeneration.generateOres();
        SolarisEntitySpawns.addSpawns();
    }
}
