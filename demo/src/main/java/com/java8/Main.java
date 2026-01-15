package com.java8;

public interface Figura {

    void desenha(Integer x);
}

public class Main {

    public static void main(String[] args) {
        System.out.println("Hello world!");

        Figura f1 = new Figura(){
            @Override
            public void desenha(Integer x) {
                 System.out.println("Desenho"+x);
            }
        };
        
        f1.desenha();

        Figura f2 = () -> System.out.println("LAMBDA");
        f2.desenha();
    }
}