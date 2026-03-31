import java.util.Scanner;

public class ClaseFinal {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String correoCorrecto = "jhamil";
        String contraseñaCorrecta = "1234";

        int intentos = 3;

        while (intentos > 0) {
            System.out.print("Ingrese su correo: ");
            String correo = sc.nextLine();

            System.out.print("Ingrese su contraseña: ");
            String contraseña = sc.nextLine();

            if (correo.equals(correoCorrecto) && contraseña.equals(contraseñaCorrecta)) {
                System.out.println("Bienvenido");
                break;
            } else {
                intentos--;

                if (intentos > 0) {
                    System.out.println("Error, te quedan " + intentos + " intentos");
                } else {
                    System.out.println("Cuenta bloqueada");
                }
            }
        }
    }
}