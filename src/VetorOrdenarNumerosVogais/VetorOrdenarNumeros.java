package VetorOrdenarNumerosVogais;

public class VetorOrdenarNumeros {

    public static void main(String[] args) {

        int[] vetorNumeros = new int[]{5, 9, 7, 50};

        for (int i = 0; i < vetorNumeros.length; i++) {
            for (int a = 0; a < vetorNumeros.length; a++) {
                if (vetorNumeros[a] < vetorNumeros[i]) {
                    int aux = vetorNumeros[i];
                    vetorNumeros[i] = vetorNumeros[a];
                    vetorNumeros[a] = aux;
                }
            }
        }

        exibirVetor(vetorNumeros);
    }

    private static void exibirVetor ( int[] vetor){
            for (int i = 0; i < vetor.length; i++) {
                System.out.println(vetor[i]);

            }
        }
    }
