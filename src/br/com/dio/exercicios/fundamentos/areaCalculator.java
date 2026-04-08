package br.com.dio.exercicios.fundamentos;

import java.util.Scanner;

/*
Escreva um código que receba o tamanho do lado de um quadrado, calcule sua área e exiba na tela

fórmula: área=lado X lado
 */
public class areaCalculator {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Qual o tamanho de um dos lados do quadrado? ");
        double sideA = scanner.nextDouble();

        double area = sideA * sideA;
        System.out.println("A area do quadrado é "+ area);

        scanner.close();
    }

}
