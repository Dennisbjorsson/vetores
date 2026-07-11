package Vetos;

import java.util.Scanner;

public class VetorNumeros {
    public static void main (String[] args){

            Scanner scanner = new Scanner(System.in);

            int [] tamanhoDoVetor = new int[4];

            System.out.print("Digite quatro números inteiro aleatorios: ");


            for(int i = 0; i < tamanhoDoVetor.length; i++) {
                System.out.print("Posição " + i + ": ");
                tamanhoDoVetor[i] = scanner.nextInt();

                if(tamanhoDoVetor[i] % 2==0){
                    tamanhoDoVetor[i] = tamanhoDoVetor[i] * 2;

                }else tamanhoDoVetor[i] = tamanhoDoVetor[i] * tamanhoDoVetor[i];
            }

            for(int i =0; i < tamanhoDoVetor.length; i++){
                System.out.println(tamanhoDoVetor[i]);
            }


            scanner.close();
        }
    }








