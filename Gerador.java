import java.util.Random;

public class Gerador {

    public static void main(String[] args){

        Random generate = new Random();
        int[] numeros = new int[6];

        int i =0;

        while(i < 6) {

            int number = generate.nextInt(60) + 1;
            boolean repetido = false;

            for (int j = 0; j < i; j++) {

                if (numeros[j] == number) {
                    repetido = true;
                    break;
                }
            }
                if (!repetido) {
                    numeros[i] = number;
                    i++;
                }
            }
                for (int n : numeros) {
                    System.out.println(n);
                }
            }
        }