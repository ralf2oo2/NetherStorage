package netherstorage;

import netherstorage.objects.R2ItemBlacklist;
import netherstorage.objects.R2Storage;
import netherstorage.objects.R2StorageType;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class R2StorageTypeRegistry {
    private List<R2StorageType> Registry = new ArrayList<>();
    private Map<String, R2ItemBlacklist> blacklists = new HashMap<>();
    public void Add(R2StorageType r2StorageType) {
        Registry.add(r2StorageType);
    }
    public void Register(R2Storage storage) {
        for (R2StorageType storageType : Registry) {
            if(!storage.AddStorageType(storageType)){
                R2DebugWriter.WriteLine("Failed to register StorageType of name '"+ storageType.Name +"', a StorageType with that name already exists");
            }
            else {
                blacklists.put(storageType.Name, new R2ItemBlacklist());
            }
        }
    }
    public R2ItemBlacklist GetBlacklist(String name){
        R2ItemBlacklist blacklist = blacklists.get(name);
        if(blacklist != null){
            return  blacklist;
        }
        return new R2ItemBlacklist();
    }
}
