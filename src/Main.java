import org.algorix.controller.Ejercicios;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Ejercicios ejer = new Ejercicios();
        System.out.println("HOLA, BIENVENIDO AL MENU ALGORIX");
        int opcion;
        do {
        System.out.println("SELECCIONE UNA ACCION A REALIZAR");
            System.out.println("1.EL NUMERO ES PAR O IMPAR?");
            System.out.println("2.EL NUMERO ES PRIMO?");
            System.out.println("3.ADIVINA EL NUMERO");
            System.out.println("");
            System.out.println("");
            System.out.println("");
            System.out.println("");
        opcion = scanner.nextInt();
        switch (opcion){
        case 1:
            ejer.ParOImpar();
            break;
            case 2:
                ejer.PrimoONo();
                break;
            case 3:
                ejer.AdivinaElNumero();
                break;
        case 6:
            System.out.println("SALIENDO");
            break;
        }
       }while(opcion != 6);
    }
}