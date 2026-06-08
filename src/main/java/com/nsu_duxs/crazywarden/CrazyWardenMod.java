package com.nsu_duxs.crazywarden;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.monster.warden.Warden;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModLoadingContext;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.event.entity.living.LivingDropsEvent;

import java.lang.module.Configuration;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Mod(CrazyWardenMod.MODID)
public class CrazyWardenMod {
    public static final String MODID = "crazywarden";

    public CrazyWardenMod(net.neoforged.fml.ModContainer modContainer) {
        modContainer.registerConfig(net.neoforged.fml.config.ModConfig.Type.SERVER, configurationFile.SPEC, "crazywarden-server.toml");
    }
}

@EventBusSubscriber(modid = CrazyWardenMod.MODID)
class WardenDropServerHandler {
    private static final Random RANDOM = new Random();
    private static List<Item> itemPool = null;


    @SubscribeEvent
    public static void onWardenDrops(LivingDropsEvent event) {
        if (!event.getEntity().level().isClientSide() && event.getEntity() instanceof Warden warden) {

            String configDimension = configurationFile.DIMENSION.get();
            ResourceLocation dimensaoAlvo = ResourceLocation.parse(configDimension); // dimensao da configuracao
            
            ResourceLocation dimensaoAtual = warden.level().dimension().location(); // dimensao que ele spawna

            if (dimensaoAtual.equals(dimensaoAlvo)) {
                
                if (itemPool == null) {
                    initializeItemPool();
                }

                if (!itemPool.isEmpty()) {
                    
                    if(configurationFile.DISABLE_WARDEN_TRUE_DROP.get() == true) event.getDrops().clear();

                    int dropMax = configurationFile.DROPS_MAX.get();
                    int dropMin = configurationFile.DROPS_MIN.get();

                    if(dropMax < dropMin) dropMax = dropMin;

                    int quantidadeDeDrops = RANDOM.nextInt(dropMax - dropMin + 1) + dropMin; 

                    // Executa o sorteio de itens individuais baseado na quantidade acima
                    for (int i = 0; i < quantidadeDeDrops; i++) {
                        
                        // Sorteia um item completamente novo a cada repetição
                        Item randomItem = itemPool.get(RANDOM.nextInt(itemPool.size()));
                        ItemStack dropStack = new ItemStack(randomItem, 1);

                        // Cria a entidade física do item no mundo
                        var itemEntity = new net.minecraft.world.entity.item.ItemEntity(
                                warden.level(),
                                warden.getX(),
                                warden.getY(),
                                warden.getZ(),
                                dropStack
                        );

                        // Adiciona o item sorteado na lista de drops
                        event.getDrops().add(itemEntity);
                    }
                }
            }
        }
    }

    private static void initializeItemPool() {
        itemPool = new ArrayList<>();
        for (Item item : BuiltInRegistries.ITEM) {
            if (item != Items.AIR) {
                itemPool.add(item);
            }
        }
    }
}