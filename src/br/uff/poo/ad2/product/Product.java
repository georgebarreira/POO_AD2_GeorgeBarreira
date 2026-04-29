package br.uff.poo.ad2.product;

public class Product {
    private String productName;
    private float pricefFloat;
    public Product(String productName, Float pricefFloat) {
        this.productName = productName;
        this.pricefFloat = pricefFloat;
    }
    public void printProduct(){
        System.out.println(this.productName + " = R$ "+ this.pricefFloat);
    }
    public String getName(){return this.productName;}
}

    



