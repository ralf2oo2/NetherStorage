package net.minecraft.src;

import forge.MinecraftForgeClient;
import net.minecraft.client.Minecraft;
import netherstorage.R2SaveHandler;
import netherstorage.R2StorageTypeRegistry;
import netherstorage.objects.R2ItemBlacklist;
import netherstorage.objects.R2Storage;
import netherstorage.objects.R2StorageType;

import javax.imageio.ImageIO;
import java.io.*;
import java.util.*;

public class mod_NetherStorage extends BaseModMp{

    public static R2SaveHandler r2SaveHandler;
    public static R2Storage Storage;
    private World prevWorld = null;

    public static R2StorageTypeRegistry storageTypeRegistry;

    // ID's
    @MLProp
    public static int r2NetherStorageBlockID = 240;
    @MLProp
    public static int r2NetherStorageItemID = 6850;
    @MLProp
    public static int r2ItemNetherBagId = 8000;

    // Blocks and Items
    public static Block r2NetherStorageBlock;
    public static Item r2NetherStorageItem;
    public static Item r2ItemNetherBag;

    public mod_NetherStorage(){

        r2SaveHandler = new R2SaveHandler();
        Storage = new R2Storage();
        storageTypeRegistry = new R2StorageTypeRegistry();
        storageTypeRegistry.Add(new R2StorageType("nether_chest", 27));

        r2NetherStorageBlock = new R2NetherStorageBlock(r2NetherStorageBlockID, Material.rock).setHardness(0.4F).setStepSound(Block.soundStoneFootstep).setBlockName("r2NetherStorageBlock");
        r2NetherStorageItem = new R2NetherStorageItem(r2NetherStorageItemID).setItemName("r2NetherStorageItem");

        ModLoader.AddName(r2NetherStorageBlock, "Nether Chest");
        ModLoader.RegisterBlock(r2NetherStorageBlock);
        ModLoader.RegisterTileEntity(R2TileEntityNetherStorage.class, "NetherStorage");

        MinecraftForgeClient.preloadTexture("/netherstorage/terrain.png");
        MinecraftForgeClient.preloadTexture("/netherstorage/items.png");

        ModLoader.AddRecipe(new ItemStack(r2NetherStorageBlock, 1), new Object[]{"XNX", "#$#", "X#X", 'X', Item.ingotGold, '#', Block.netherrack, '$', Block.chest, 'N', new ItemStack(r2NetherStorageItem, 1, 2)});
        ModLoader.AddRecipe(new ItemStack(r2NetherStorageItem,1 ,0), new Object[]{"XNX", "$$$", "XXX", 'X', Block.netherrack, '$', Item.paper, 'N', Item.slimeBall});
        ModLoader.AddRecipe(new ItemStack(r2NetherStorageItem,1 ,1), new Object[]{"XNX", "X$X", "X#X", 'X', Block.netherrack, '#', Item.ingotGold, '$', Block.obsidian, 'N', Item.redstoneRepeater});
        ModLoader.AddRecipe(new ItemStack(r2NetherStorageItem,1 ,2), new Object[]{"XNX", "N$N", "XNX", 'X', Item.lightStoneDust, '$', Item.diamond, 'N', Block.obsidian});

        ModLoader.AddName(new ItemStack(r2NetherStorageItem,1 ,0), "Nether Label");
        ModLoader.AddName(new ItemStack(r2NetherStorageItem,1 ,1), "Nether Channel Editor");
        ModLoader.AddName(new ItemStack(r2NetherStorageItem,1 ,2), "Nether Core");

        ModLoader.SetInGameHook(this, true, false);
        try{
            ModLoader.getMinecraftInstance().renderEngine.registerTextureFX(new R2TextureAnimationBlock(3, 1, ImageIO.read(Minecraft.class.getResource("/netherstorage/netherchestfx.png")), 1));
            ModLoader.getMinecraftInstance().renderEngine.registerTextureFX(new R2TextureAnimationItem(2, 1, ImageIO.read(Minecraft.class.getResource("/netherstorage/nethercorefx.png")), 1));
        }
        catch (Exception e){

        }
    }
    @Override
    public String Version() {
        return "1.1.0";
    }
    @Override
    public boolean OnTickInGame(Minecraft game) {
        if(game.theWorld != null){
            if(prevWorld == null || prevWorld != game.theWorld){
                Storage.disposeData();
                storageTypeRegistry.Register(Storage);
                prevWorld = game.theWorld;
                r2SaveHandler.LoadStorage(Storage, GetWorldSaveLocation(game.theWorld));
            }
        }
        return true;
    }
    public static R2ItemBlacklist getBlacklist(String name){
        return storageTypeRegistry.GetBlacklist(name);
    }
    public File GetWorldSaveLocation(World world) {
        return world.saveHandler instanceof SaveHandler ? ((SaveHandler)world.saveHandler).getSaveDirectory() : null;
    }

}
