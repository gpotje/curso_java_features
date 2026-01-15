package main.java.com.java8;

import java.util.Collections;
import java.util.Comparator;

import com.java8.Produto;

class OrdenaProdutoPorPreco implements Comparator<Produto>{
    public int compare(Produto p1,Produto p2){
        return p1.getPrice().compareTo(p2.getPrice());
    }
}

public class steam_ {

    public static void main(String[] args) {
        
       var listProduto =  Produto.geraListProdut();

         listProduto.stream()
        .filter((p) -> p.getName().contains("geladeira"))
        .sorted((p1,p2) -> p1.getPrice().compareTo(p2.getPrice()))
        .map(p -> p.getName().toUpperCase())
        .forEach(System.out::println);

    }
}
