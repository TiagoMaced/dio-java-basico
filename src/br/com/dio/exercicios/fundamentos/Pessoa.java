package br.com.dio.exercicios.fundamentos;

import java.time.LocalDate;
import java.util.Scanner;

/*
Escreva um código que receba o nome e o ano de nascimento de alguém e imprima na tela a seguinte mensagem: "Olá 'Fulano' você tem 'X' anos"
 */

public class Pessoa {
    public static void main(String[] args) {


        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite seu nome");
        String name = scanner.next();

        System.out.println("Digite o ano em que voce nasceu");
        int birthYear = scanner.nextInt();

        int currentYear = LocalDate.now().getYear();
        int age = currentYear - birthYear;

        System.out.println(name + " voce tem " + age + " anos");
        scanner.close();
    }
}
