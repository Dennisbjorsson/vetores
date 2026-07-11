package Vetos;

import java.util.Scanner;

public class InverterVogais {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite um nome: ");
        String nome = scanner.nextLine();

        char[] letras = nome.toCharArray();

        for(int i = letras.length -1; i >= 0; i--){
            System.out.println(letras[i]);
        }

        scanner.close();



    }







    }







