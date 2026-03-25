//Nome: Marcos Schuart Nobre de Lima Palhares
//Matrícula: 1261931350

import java.util.*;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner leia = new Scanner(System.in);

        int multiplicador= 1,N;

        System.out.println("Digite o número:");
        N = leia.nextInt();

        while (multiplicador<=10) {
           int resultado = N*multiplicador;
            System.out.printf("%d x %d = %d\n",N,multiplicador,resultado);
            multiplicador++;
        }
    }
}
