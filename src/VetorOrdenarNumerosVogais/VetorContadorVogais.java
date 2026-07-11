package VetorOrdenarNumerosVogais;

import java.util.Scanner;

public class VetorContadorVogais {

    public static void  main (String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite um nome : ");
        String nome= scanner.nextLine();

        char[] letras = nome.toLowerCase().toCharArray();

        int quantidadeDeVogais =0;

        for(int i =0; i < letras.length; i++) {
            if(letras[i] == 'a'||
                    letras[i]== 'e'||
                    letras[i]== 'i' ||
                    letras[i]== 'o' ||
                    letras[i]== 'u' ){

                quantidadeDeVogais++;

            }

        }
        System.out.println("Quantidade de vogais: " + quantidadeDeVogais);

        scanner.close();
    }


    }

