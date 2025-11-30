package tn.esprit.Gestion_des_Départements.main;

import tn.esprit.Gestion_des_Départements.entities.*;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        ProductManagement gestion = new ProductManagement();


        List<Product> products = new ArrayList<>();
        products.add(new Product(3, "Clavier", 120));
        products.add(new Product(1, "PC", 2000));
        products.add(new Product(2, "Souris", 50));


        System.out.println("---- Affichage des produits ----");
        gestion.displayProducts(products, p -> System.out.println(p));


        System.out.println("\n---- Produits prix > 100 ----");
        gestion.displayProductsByFilter(
                products,
                p -> p.getPrix() > 100,
                p -> System.out.println(p)
        );


        System.out.println("\n---- Noms des produits ----");
        String noms = gestion.returnProductsNames(products, Product::getNom);
        System.out.println(noms);


        Product pNew = gestion.createProduct(
                () -> new Product(4, "Casque", 300)
        );
        products.add(pNew);


        System.out.println("\n---- Tri par ID ----");
        List<Product> sorted =
                gestion.sortProductsById(
                        products,
                        Comparator.comparing(Product::getId)
                );

        sorted.forEach(System.out::println);


        System.out.println("\n---- Stream ----");
        gestion.convertToStream(products)
                .filter(p -> p.getPrix() < 500)
                .forEach(System.out::println);
    }
}
