import java.util.Scanner;

public class Automovil {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
        System.out.println("Sistema Experto: Diagnóstico de Fallas en Automóvil");
        System.out.println("Responde con 'si' o 'no' según corresponda.\n");

        System.out.print("¿El auto no arranca? ");
        String noArranca = sc.nextLine().trim().toLowerCase();
        if (noArranca.equals("si")) {
            System.out.print("¿Las luces del tablero están apagadas? ");
            String lucesApagadas = sc.nextLine().trim().toLowerCase();
            if (lucesApagadas.equals("si")) {
                System.out.println("Posible causa: batería descargada.");
                sc.close();
                return;
            } else {
                System.out.print("¿Las luces del tablero están encendidas? ");
                String lucesEncendidas = sc.nextLine().trim().toLowerCase();
                if (lucesEncendidas.equals("si")) {
                    System.out.println("Posible causa: fallo en el motor de arranque.");
                    sc.close();
                    return;
                }
            }
        }

        System.out.print("¿El auto arranca pero se apaga al acelerar? ");
        String seApaga = sc.nextLine().trim().toLowerCase();
        if (seApaga.equals("si")) {
            System.out.println("Posible causa: problema en el suministro de combustible.");
            sc.close();
            return;
        }

        System.out.print("¿El auto tiene humo negro por el escape? ");
        String humoNegro = sc.nextLine().trim().toLowerCase();
        if (humoNegro.equals("si")) {
            System.out.println("Posible causa: mezcla rica de combustible.");
            sc.close();
            return;
        }

        System.out.print("¿El auto tiene humo blanco constante? ");
        String humoBlanco = sc.nextLine().trim().toLowerCase();
        if (humoBlanco.equals("si")) {
            System.out.println("Posible causa: falla en la junta de culata.");
            sc.close();
            return;
        }

        System.out.println("No se pudo determinar la causa con la información proporcionada.");
        sc.close();
    }
}