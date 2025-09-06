package netherstorage.objects;

import net.minecraft.src.ItemStack;

import java.util.HashMap;
import java.util.Map;

public class R2StorageContainerHierarchy {
    private Map<String, R2StorageContainerMap> containerMaps = new HashMap<>();
    public String Name;
    public int InventorySize;
    public R2StorageContainerHierarchy(String name, int inventorySize) {
        Name = name;
        InventorySize = inventorySize;
    }

    public ItemStack[] GetContainer(String owner, String key) {
        if(!containerMaps.containsKey(owner)) containerMaps.put(owner, new R2StorageContainerMap(InventorySize));
        R2StorageContainerMap storageContainerMap = containerMaps.get(owner);
        return storageContainerMap.GetContainer(key);
    }
    public String GetLabel(String owner, String key) {
        if(!containerMaps.containsKey(owner)) containerMaps.put(owner, new R2StorageContainerMap(InventorySize));
        R2StorageContainerMap storageContainerMap = containerMaps.get(owner);
        return storageContainerMap.GetLabel(key);
    }
    public boolean SetContainer(ItemStack[] container, String owner, String key) {
        if(!containerMaps.containsKey(owner)) containerMaps.put(owner, new R2StorageContainerMap(InventorySize));
        R2StorageContainerMap storageContainerMap = containerMaps.get(owner);
        return storageContainerMap.SetContainer(container, key);
    }
    public boolean SetLabel(String label, String owner, String key) {
        if(!containerMaps.containsKey(owner)) containerMaps.put(owner, new R2StorageContainerMap(InventorySize));
        R2StorageContainerMap storageContainerMap = containerMaps.get(owner);
        return storageContainerMap.SetLabel(label, key);
    }

}
