package main.java.com.java8;

import java.util.List;

import com.java8.Produto;

@FunctionalInterface
public interface Figura2D {
    public void desenha(Double largura, Double altura);
}

class Retangulo{
    public void desenhaRetangulo(Double largura, Double altura){
        System.out.println("Desenha retâgulo de Largura: "
            + largura + "e Altura: " + altura
        );
    }
}

class Impressora{
    public static void imprime(Produto p){
        System.out.println(p.getName() +" - " + p.getPrice());
    }
}


public class MethodReference {

    public static void main(String[] args) {

     /*
        Exemplo 2 lambda -> method reference
    */
        System.out.println("Teste");
        
        //lambda expression
        Figura2D f1 = (a,l) -> System.out.println("Desenha retâgulo de Largura: " + l + "e Altura: " + a);
        f1.desenha(8.0, 5.0);
    
        //Objeto especifivo
        Retangulo ret = new Retangulo();
        //Merhod reference 
        Figura2D f2 = ret::desenhaRetangulo;

        f2.desenha(8.0, 5.0);

    /*
        Exemplo 2  method static

    */

         var listaProduto = Produto.geraListProdut();

         listaProduto.forEach((p)-> System.out.println(p));

        listaProduto.forEach(Impressora::imprime);

        listaProduto.forEach(Produto::imprime);
    }



}
