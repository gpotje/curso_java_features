package com.java8;

import java.nio.file.StandardWatchEventKinds;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class Produto {

    private String name;
    private Double price;


    public Produto() {
    }
    

    public Produto(String name, Double price) {
        this.name = name;
        this.price = price;
    }


    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getPrice() {
        return this.price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public static List<Produto> geraListProdut(){
        List listP = new ArrayList();
        listP.add(new Produto("geladeira Brastemp Frost Free Duplex",2799.00));
        listP.add(new Produto("geladeira Consul Cycle Defrost Duplex 334 L",2654.00));
        listP.add(new Produto("brastemp BRM44HK 375 L Frost Free",3000.00));
        listP.add(new Produto("panasonic NR-BT50BD1X 435 L Frost Free",3399.00));
        return listP;
    }

    @Override
    public String toString() {
        String p = "Nome: "+this.name+" Price: "+this.price; 
        return p;
    }

    public void imprime(){
        System.out.println(this.getName() +" - " + this.getPrice());
    }

}
