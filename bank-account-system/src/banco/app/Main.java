package banco.app;

import banco.model.Cliente;
import banco.model.CuentaBancaria;
import banco.model.Transaccion;
import banco.utils.Consola;

import java.util.ArrayList;
import java.util.List;

public class Main {

    // Lista de clientes registrados (soporta múltiples usuarios)
    private static List<Cliente> clientes = new ArrayList<>();

    public static void main(String[] args) {

        int opcion;

        do {
            Consola.titulo("Bienvenido a Tu Sistema Bancario");
            System.out.println("1. Ingresar a la banca en línea");
            System.out.println("2. Registrarse");
            System.out.println("3. Salir");
            Consola.separador();

            opcion = Consola.pedirEntero("-> ");

            switch (opcion) {
                case 1:
                    if (clientes.isEmpty()) {
                        System.out.println("⚠️  No hay clientes registrados. Regístrate primero.\n");
                        break;
                    }

                    String emailLogin    = Consola.pedirTexto("Email: ");
                    String passwordLogin = Consola.pedirTexto("Contraseña: ");
                    Cliente clienteEncontrado = buscarCliente(emailLogin, passwordLogin);

                    if (clienteEncontrado == null) {
                        System.out.println("❌ Credenciales incorrectas.\n");
                        break;
                    }

                    System.out.println("✅ Bienvenido, " + clienteEncontrado.getNombre() + "!\n");
                    menuBancario(clienteEncontrado);
                    break;

                case 2:
                    Consola.titulo("Registro de Cliente");

                    String nombre   = Consola.pedirTexto("Nombre: ");
                    String apellido = Consola.pedirTexto("Apellido: ");
                    String email    = Consola.pedirTexto("Email: ");

                    if (emailExiste(email)) {
                        System.out.println("⚠️  Ese email ya está registrado.\n");
                        break;
                    }

                    String telefono = Consola.pedirTexto("Teléfono: ");
                    String password = Consola.pedirTexto("Contraseña: ");

                    Cliente nuevoCliente = new Cliente(nombre, apellido, email, telefono, password);
                    CuentaBancaria nuevaCuenta = new CuentaBancaria(nuevoCliente, "AHORRO", "0001");
                    nuevoCliente.agregarCuenta(nuevaCuenta);
                    clientes.add(nuevoCliente);

                    System.out.println("✅ Cuenta creada exitosamente. ¡Bienvenido, " + nombre + "!\n");
                    break;

                case 3:
                    System.out.println("👋 Saliendo del sistema...");
                    break;

                default:
                    System.out.println("⚠️  Opción no válida.\n");
            }

        } while (opcion != 3);
    }

    // Menú bancario
    private static void menuBancario(Cliente cliente) {

        CuentaBancaria cuenta = cliente.getCuentas().get(0);
        int opcionBanco;

        do {
            Consola.titulo("MENÚ BANCARIO");
            System.out.println("Titular: " + cliente.getNombre() + " " + cliente.getApellido());
            Consola.separador();
            System.out.println("1. Ver saldo");
            System.out.println("2. Depositar");
            System.out.println("3. Retirar");
            System.out.println("4. Ver historial");
            System.out.println("5. Cerrar sesión");
            Consola.separador();

            opcionBanco = Consola.pedirEntero("-> ");

            switch (opcionBanco) {
                case 1:
                    System.out.printf("💰 Saldo actual: $%.2f%n%n", cuenta.getSaldo());
                    break;

                case 2:
                    double deposito = Consola.pedirMonto("Monto a depositar: $");
                    cuenta.depositar(deposito);
                    break;

                case 3:
                    double retiro = Consola.pedirMonto("Monto a retirar: $");
                    cuenta.retirar(retiro);
                    break;

                case 4:
                    mostrarHistorial(cuenta);
                    break;

                case 5:
                    System.out.println("🔒 Sesión cerrada.\n");
                    break;

                default:
                    System.out.println("⚠️  Opción no válida.\n");
            }

        } while (opcionBanco != 5);
    }

    // Historial
    private static void mostrarHistorial(CuentaBancaria cuenta) {
        List<Transaccion> historial = cuenta.getHistorial();

        if (historial.isEmpty()) {
            System.out.println("📭 No hay transacciones registradas.\n");
            return;
        }

        Consola.titulo("HISTORIAL DE TRANSACCIONES");
        for (Transaccion t : historial) {
            System.out.printf("[%s]  %-10s  $%.2f%n",
                    t.getFecha(), t.getTipo(), t.getMonto());
        }
        System.out.println();
    }

    // Buscar cliente
    private static Cliente buscarCliente(String email, String password) {
        for (Cliente c : clientes) {
            if (c.getEmail().equals(email) && c.getPassword().equals(password)) {
                return c;
            }
        }
        return null;
    }

    //  Validar email duplicado
    private static boolean emailExiste(String email) {
        for (Cliente c : clientes) {
            if (c.getEmail().equals(email)) {
                return true;
            }
        }
        return false;
    }
}
