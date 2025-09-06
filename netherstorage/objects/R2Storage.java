package netherstorage.objects;

import net.minecraft.src.ItemStack;

import java.util.HashMap;
import java.util.Map;

public class R2Storage {
    private Map<String, R2StorageContainerHierarchy> data = new HashMap<>();
    public boolean AddStorageType(R2StorageType storageType){
        if(data.containsKey(storageType.Name)) return false;
        data.put(storageType.Name, new R2StorageContainerHierarchy(storageType.Name, storageType.InventorySize));
        return true;
    }
    public ItemStack[] GetContainer(String name, String owner, String key) {
        if(!data.containsKey(name)) return null;
        R2StorageContainerHierarchy hierarchy = data.get(name);
        return hierarchy.GetContainer(owner, key);
    }
    public String GetLabel(String name, String owner, String key) {
        if(!data.containsKey(name)) return null;
        R2StorageContainerHierarchy hierarchy = data.get(name);
        return hierarchy.GetLabel(owner, key);
    }
    public boolean SetContainer(ItemStack[] container, String name, String owner, String key) {
        if(!data.containsKey(name)) return false;
        R2StorageContainerHierarchy hierarchy = data.get(name);
        return hierarchy.SetContainer(container, owner, key);
    }
    public boolean SetLabel(String label,String name, String owner, String key) {
        if(!data.containsKey(name)) return false;
        R2StorageContainerHierarchy hierarchy = data.get(name);
        return hierarchy.SetLabel(label, owner, key);
    }

    public void disposeData(){
        data.clear();
    }
}
