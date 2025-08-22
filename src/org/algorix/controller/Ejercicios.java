package org.algorix.controller;

import java.util.Random;
import java.util.Scanner;

public class Ejercicios {
    Scanner scanner = new Scanner(System.in);
    Random rd = new Random();
    int numero;
    int contador;

    public void ParOImpar() {
        System.out.println("PAR O IMPAR?");
        System.out.println("INGRESE UN NUMERO A VERIFICAR");
        numero = scanner.nextInt();
        if (numero % 2 == 0) {
            System.out.println("El numero es par");
        } else {
            System.out.println("El numero es impar");
        }
        System.out.println("-----------------------------------------------------------------");
    }

    public void PrimoONo(){
        System.out.println("ES PRIMO, O NO?");
        System.out.println("INGRESE EL NUMERO A VERIFICAR");
        numero = scanner.nextInt();
        for (int i = 1; i <= numero; i++){
            if (numero %1 ==0){
                contador++;
            }
        }
        if (contador >2){
            System.out.println("NO ES PRIMO");
        }else {
            System.out.println("ES PRIMO");
        }
        System.out.println("-----------------------------------------------------------------");
    }


    public void AdivinaElNumero() {
        System.out.println("CREES PODER ADIVINAR EL NUMERO?");

        int nrandom = rd.nextInt(10) + 1;
        boolean T = false;
        while (T == false) {
            System.out.println("INGRESA EL NUMERO QUE CREES QUE ES");
            numero = scanner.nextInt();
            if (numero == nrandom) {
                System.out.println("Adivinaste el numero es: " + nrandom);
                T = true;
            } else {
                System.out.println("mas suerte la proxima, el numero era: " + nrandom);

            }
        }
        System.out.println("-----------------------------------------------------------------");
    }

    public void Conversion(){

    }
}
