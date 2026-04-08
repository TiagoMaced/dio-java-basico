package br.com.dio.exercicios.fundamentos;

import java.util.Scanner;
/*
Escreva um código que receba o nome e a idade de 2 pessoas e imprima a diferença de idade entre elas
 */
public class ageComparator {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Qual nome da primeira pessoa ?");
        String  name1 = scanner.next();

        System.out.println("Qual a idade da priemira pessoa?");
        int age1 = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Qual nome da segunda pessoa?");
        String name2 = scanner.next();

        System.out.println("Qual a idade da segunda pessoa?");
        int age2 = scanner.nextInt();
        scanner.nextLine();

        int difference = Math.abs(age1-age2);
        System.out.println("A diferença de idade entre: " + name1 + " e " + name2 + " é " + difference + " ano(s).");

        scanner.close();
    }
}
