package netherstorage.objects;

import net.minecraft.src.ItemStack;

import java.util.HashMap;
import java.util.Map;

public class R2StorageContainerMap {
    private Map<String, ItemStack[]> containerMap = new HashMap<>();
    private Map<String, String> labelMap = new HashMap<>();
    public int InventorySize;
    public R2StorageContainerMap(int inventorySize){
        InventorySize = inventorySize;
    }

    public ItemStack[] GetContainer(String key){
        if(!containerMap.containsKey(key)) containerMap.put(key, new ItemStack[InventorySize]);
        return containerMap.get(key);
    }
    public String GetLabel(String key){
        if(!containerMap.containsKey(key)) labelMap.put(key, "");
        return labelMap.get(key);
    }
    public boolean SetContainer(ItemStack[] inventory, String key){
        containerMap.put(key, inventory);
        return true;
    }
    public boolean SetLabel(String label, String key){
        labelMap.put(key, label);
        return true;
    }
}
