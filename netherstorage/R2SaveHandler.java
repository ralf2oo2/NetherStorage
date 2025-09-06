package netherstorage;

import net.minecraft.src.*;
import netherstorage.objects.R2Storage;
import netherstorage.objects.R2StorageContainerHierarchy;
import sun.reflect.generics.reflectiveObjects.NotImplementedException;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Iterator;

public class R2SaveHandler {
    private long prevSaveTime = 0;
    public boolean LoadStorage(R2Storage storage, File savePath)
    {
        try{
            File storageFile = new File(savePath, "netherstorage.dat");

            if(!storageFile.exists()) {
                CompressedStreamTools.writeGzippedCompoundToOutputStream(new NBTTagCompound(), new FileOutputStream(storageFile));
            }

            NBTTagCompound tagCompound =  CompressedStreamTools.func_1138_a(new FileInputStream(storageFile));
            if(!tagCompound.hasKey("storage_version")) {
                LoadStorageV0(storage, tagCompound);
                R2DebugWriter.WriteLine("Older save format found, Attempting to load file...");
            }
            else {
                int storageVersion = tagCompound.getInteger("storage_version");
                switch (storageVersion)
                {
                    case 1:
                        LoadStorageV1(tagCompound);
                        break;
                }
            }
        }
        catch (Exception e){
            R2DebugWriter.WriteLine("Loading failed");
            return false;
        }
        return true;
    }

    // Only used for loading older save formats
    private boolean LoadStorageV0(R2Storage storage, NBTTagCompound tagCompound){
        R2StorageContainerHierarchy storageContainer = new R2StorageContainerHierarchy("nether_chest", 27);

        NBTTagCompound storageCompound = tagCompound.getCompoundTag("storage");
        NBTTagCompound keyCompound = tagCompound.getCompoundTag("keys");
        Iterator iterator = keyCompound.func_28110_c().iterator();
        while(iterator.hasNext()) {
            NBTBase nbtBaseKey = (NBTBase)iterator.next();
            if(nbtBaseKey instanceof NBTTagString) {
                NBTTagString nbtTagStringKey = (NBTTagString)nbtBaseKey;
                String keyString = nbtTagStringKey.stringValue;x
                NBTTagCompound entryCompound = storageCompound.getCompoundTag(keyString);
                if(entryCompound.hasKey("label"))
                {
                    storage.SetLabel(entryCompound.getString("label"), "nether_chest", "", keyString);
                }
                NBTTagList keyInvCompound = entryCompound.getTagList("inventory");
                ItemStack[] inventory = new ItemStack[32];
                for (int index = 0; index < keyInvCompound.tagCount(); index++) {
                    NBTTagCompound nBTTagCompound4 = (NBTTagCompound)keyInvCompound.tagAt(index);
                    int i5 = nBTTagCompound4.getByte("Slot") & 255;
                    if(i5 >= 0 && i5 < inventory.length) {
                        inventory[i5] = new ItemStack(nBTTagCompound4);
                    }
                }
                storage.SetContainer(inventory, "nether_chest", "", keyString);
            }
        }
        return true;
    }
    private R2Storage LoadStorageV1(NBTTagCompound tagCompound){
        throw new NotImplementedException();
    }

    public void saveStorage(World world){

    }
}
