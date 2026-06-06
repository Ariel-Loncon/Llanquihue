package model;
import java.util.Scanner;

public class Scan {
    private final Scanner scanner;

    public Scan() {
        this.scanner = new Scanner(System.in);
    }
    public String leerCadena(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine();
    }
    public RUT leerRUT(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                String rutIn = scanner.nextLine();
                return new RUT(rutIn);
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage() + " Inténtelo de nuevo.");
            }
        }
    }


    public void cerrar() {
        scanner.close();
    }
}
