package br.uff.poo.ad2.mall;
import java.util.HashSet;
import java.util.Set;

import br.uff.poo.ad2.store.Store;
public class Mall{
    private String mallName; 
    private Set<Store> stores;
    
    public Mall(String name){
        this.mallName = name;
        this.stores = new HashSet<>();
    }
    public String getName() {return this.mallName;}
    public void addStore(Store store){
        stores.add(store);
    }

    public Store getStore(String storeName){
        for (Store s : stores){
            if (s.getName().equalsIgnoreCase(storeName)) {
                return s;
            }
        }
        return null;
    }
}
