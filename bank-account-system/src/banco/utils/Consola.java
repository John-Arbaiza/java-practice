package banco.utils;

import java.util.Scanner;

public class Consola {

    private static final Scanner SCANNER = new Scanner(System.in);

    //Se encarga de leer strings no vacios
    public static String pedirTexto(String mensaje) {
        String valor;
        do{
            System.out.println(mensaje);
            valor = SCANNER.nextLine().trim();
            if(valor.isEmpty()){
                System.out.println("⚠️  Este campo no puede estar vacío.");
            }
        }while (valor.isEmpty());
        return  valor;
    }

    // Se encarga de leer int con validacion
    public static int pedirEntero(String mensaje){
        int valor;
        while (true){
            System.out.println(mensaje);
            try{
                valor = Integer.parseInt(SCANNER.nextLine().trim());
                return valor;
            }catch (NumberFormatException e){
                System.out.println("⚠️  Ingresa un número entero válido.");
            }
        }
    }

    // Se encarga de leer los double con validacion
    public static double pedirDecimal(String mensaje){
        double valor;
        while (true){
            System.out.println(mensaje);
            try {
                valor = Double.parseDouble(SCANNER.nextLine().trim());
                return valor;
            } catch (NumberFormatException e) {
                System.out.println("⚠️  Ingresa un número válido (ej: 100.50).");
            }
        }
    }

    // se encarga de leer los double positivo (útil para montos)
    public static double pedirMonto(String mensaje) {
        double monto;
        do {
            monto = pedirDecimal(mensaje);
            if (monto <= 0) {
                System.out.println("⚠️  El monto debe ser mayor a cero.");
            }
        } while (monto <= 0);
        return monto;
    }

    // separador visual
    public static void separador() {
        System.out.println("=========================================");
    }

    // para tener los titulos centrados
    public static void titulo(String texto) {
        separador();
        System.out.println("   " + texto);
        separador();
    }
}
