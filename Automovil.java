import java.util.Scanner;

public class Automovil {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Sistema Experto (básico): Diagnóstico de Fallas en Automóvil");
        System.out.println("Responde con 'si' o 'no'.\n");

        String r;             
        String resultado = null; 

        // 1) ¿No arranca?
        System.out.print("¿El auto no arranca? ");
        r = sc.nextLine().trim();
        if (r.equalsIgnoreCase("si")) {
            System.out.print("¿Las luces del tablero están apagadas? ");
            r = sc.nextLine().trim();
            if (r.equalsIgnoreCase("si")) {
                resultado = "batería descargada";
            } else {
                System.out.print("¿Las luces del tablero están encendidas? ");
                r = sc.nextLine().trim();
                if (r.equalsIgnoreCase("si")) {
                    resultado = "fallo en el motor de arranque";
                }
            }
        }

        // 2) ¿Arranca y se apaga al acelerar?
        if (resultado == null) {
            System.out.print("¿El auto arranca pero se apaga al acelerar? ");
            r = sc.nextLine().trim();
            if (r.equalsIgnoreCase("si")) {
                resultado = "problema en el suministro de combustible";
            }
        }

        // 3) ¿Humo negro?
        if (resultado == null) {
            System.out.print("¿El auto tiene humo negro por el escape? ");
            r = sc.nextLine().trim();
            if (r.equalsIgnoreCase("si")) {
                resultado = "mezcla rica de combustible";
            }
        }

        // 4) ¿Humo blanco constante?
        if (resultado == null) {
            System.out.print("¿El auto tiene humo blanco constante? ");
            r = sc.nextLine().trim();
            if (r.equalsIgnoreCase("si")) {
                resultado = "posible falla en la junta de culata";
            }
        }

        // Resultado final
        if (resultado != null) {
            System.out.println("Posible causa: " + resultado + ".");
        } else {
            System.out.println("No se pudo determinar la causa con la información proporcionada.");
        }

        sc.close();
    }
}
