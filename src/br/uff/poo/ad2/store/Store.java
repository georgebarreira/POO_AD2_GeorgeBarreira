package br.uff.poo.ad2.store;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import java.util.HashMap;

import java.util.Map;

import br.uff.poo.ad2.product.Product;

public class Store{
    private String storeName;
    private Map<Product , Integer> stock;
    
    public Store(String name){
        this.storeName = name;
        this.stock = new HashMap<>();
    }

    public String getName(){return this.storeName;}
    
    public void addProduct(Product product, int amount){
        stock.put(product, amount);
    }

    public int getTotalQuantity(){
        int total = 0;
        for (int q : stock.values()){
            total += q;
        }
        return total;
    }

    public void printInfo(){
        for (Product p : stock.keySet()){
            p.printProduct();
        }
    }

    public static Store buildStore(String filename) throws IOException {
        filename = "src/br/uff/poo/ad2/files/" + filename;
        BufferedReader reader = new BufferedReader(new FileReader(filename));
        String storeName = reader.readLine();
        Store newStore = new Store(storeName);

        String line;
        while (((line = reader.readLine()) != null)) {
            String[] data = line.split(";");
            if (data.length == 3){
                String productName = data[0].trim();
                //System.out.println("Produto Lido: " + productName);
                float price = Float.parseFloat(data[1].trim());
                //System.out.println("Preço Lido: " + price);
                int quantity = Integer.parseInt(data[2].trim());
               // System.out.println("Quantidade Lida: " + quantity);
                newStore.addProduct(new Product(productName, price), quantity);
                
            }
            
        }
        reader.close();
        return newStore;
    }
}   

