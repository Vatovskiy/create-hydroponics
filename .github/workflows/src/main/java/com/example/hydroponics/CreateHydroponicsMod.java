package com.example.hydroponics;

import com.example.hydroponics.content.ModBlockEntities;
import com.example.hydroponics.content.ModBlocks;
import com.example.hydroponics.content.ModItems;
import com.example.hydroponics.content.SprinklerMovementBehaviour;
import com.simibubi.create.api.behaviour.movement.MovementBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;

@Mod(CreateHydroponicsMod.MOD_ID)
public class CreateHydroponicsMod {
    public static final String MOD_ID = "create_hydroponics";

    public CreateHydroponicsMod(IEventBus modEventBus) {
        ModBlocks.register(modEventBus);
        ModItems.register(modEventBus);
        ModBlockEntities.register(modEventBus);
        modEventBus.addListener(this::commonSetup);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            MovementBehaviour.REGISTRY.register(ModBlocks.SPRINKLER_1X1.get(), new SprinklerMovementBehaviour());
            MovementBehaviour.REGISTRY.register(ModBlocks.SPRINKLER_3X3.get(), new SprinklerMovementBehaviour());
            MovementBehaviour.REGISTRY.register(ModBlocks.SPRINKLER_5X5.get(), new SprinklerMovementBehaviour());
        });
    }
}
