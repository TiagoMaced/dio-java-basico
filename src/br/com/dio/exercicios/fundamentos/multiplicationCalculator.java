package br.com.dio.exercicios.fundamentos;

import java.util.Scanner;

/*
Escreva um código onde o usuário entra com um número e seja gerada a tabuada de 1 até 10 desse número;
 */
public class multiplicationCalculator {


    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite um numero");

        int multiplicador = scanner.nextInt();

       for (int i = 0; i <=10; i++){
           System.out.printf("%d x %d = %d%n", multiplicador, i, multiplicador * i);
       }

       scanner.close();
    }
}
