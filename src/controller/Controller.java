package controller;

public class Controller {
    public static int counter;
    public int negativeShow(int[] vector, int length) {

        /*
       
                CONDIÇÃO DE PARADA:
                    Se a variável "length" conter o valor 0, o método retornará a variável estática "counter". 

                COMO ESCREVER A FUNÇÃO PARA O TERMO "N" EM FUNÇÃO DO TERMO ANTERIOR:
                    Conforme "N", no caso, "length", for reprovado no primeiro teste (length == 0), será feito um segundo teste que
                    verificará se o valor no índice representado por "vector[length]" é menor que 0. Caso seja, o contador é incrementado
                    em um e, por último, a função retorna ela mesma com o valor de "length" decrementado em um.
        
        */

        if (length == 0) {
            return counter;
        }
        if (vector[length] < 0) {
            Controller.counter++;
        }
        return negativeShow(vector, --length);
    }
}
