package br.uff.poo.ad2.main;

import java.util.Scanner;

import br.uff.poo.ad2.mall.Mall;
import br.uff.poo.ad2.product.Product;
import br.uff.poo.ad2.store.Store;

public class Main{
    public static void main(String[] args) throws Exception {

        // Também disponivel em : https://github.com/georgebarreira/POO_AD2_GeorgeBarreira.git


        //Product test
       
        /*Product p  = new Product("Raiban",Float.valueOf("33.5")); 
        p.printProduct();
        System.out.println(p.getName());
        */
       /*  Store s = Store.buildStore("loja1.txt");
        System.err.println("Nome da loja: " + s.getName());*/
        
        
        
        
        
        Scanner scanner = new Scanner(System.in);
        Mall ad2Mall = new Mall("Poo AD2 Mall");

        System.out.println("Bem vindo(a) ao sistema de Gerenciamento de Lojas AD2-POO");
        System.out.println("Quantas Lojas serão cadastradas?");
        int storeNumber = scanner.nextInt();
        scanner.nextLine();

        for (int i = 1 ; i <= storeNumber ; i++){
            System.out.println("Arquivo da loja " + i + ": ");
            String file = scanner.nextLine();
            System.err.println("Arquivo lido: " + file);
            try {
                ad2Mall.addStore(Store.buildStore(file));
            } catch (Exception e){
                System.out.println("Erro ao ler arquivo " + e.getMessage());
            }
            
        }

        while (true) {
            System.out.print("Escolha uma loja ou 0 para sair: ");
            String choice = scanner.nextLine();

            if ("0".equals(choice)) break;
            
            Store selected = ad2Mall.getStore(choice);
            if (selected != null){
                System.out.println("Total de produtos= " + selected.getTotalQuantity());
                System.out.print("Exibir Detalhes ('s' ou 'n')");
                if (scanner.nextLine().equalsIgnoreCase("s")){
                    selected.printInfo();
                }
            } else {
                System.out.println("Loja não encontrada.");
            }
            
        }
        scanner.close();


    }
}
