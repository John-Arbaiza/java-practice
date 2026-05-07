package banco.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class CuentaBancaria {

    // Definiendo los atributos principales
    private Cliente cliente;
    private String tipoCuenta;
    private String numeroCuenta;
    private double saldo;
    private LocalDate fechaRegistroCuenta;
    private List<Transaccion> historial = new ArrayList<>();

    public enum EstadoCuenta {
        ACTIVA, BLOQUEADA, CERRADA
    }

    private EstadoCuenta estado;

    // definiendo el constructor
    public CuentaBancaria(Cliente cliente, String tipoCuenta, String numeroCuenta) {
        this.cliente = cliente;
        this.tipoCuenta = tipoCuenta;
        this.numeroCuenta = numeroCuenta;
        this.saldo = 0;
        this.fechaRegistroCuenta = LocalDate.now();
        this.estado = EstadoCuenta.ACTIVA;
    }

    public void depositar(double monto) {
        if(estado != EstadoCuenta.ACTIVA){
            System.out.println("La cuenta no está activa");
        } else{
            if (monto > 0) {
                saldo += monto;
                historial.add(new Transaccion("DEPOSITO", monto));
            }
        }
    }

    public void retirar(double monto) {
        if(monto <= 0){
            System.out.println(" El monto debe ser mayor a cero.");
        } else if (monto > saldo) {
            System.out.println(" Fondos insuficientes. Saldo: $" + saldo);
        } else{
            saldo -= monto;
            historial.add(new Transaccion("Retiro", monto));
            System.out.println("Retiro Exitoso");
        }
    }
    public double getSaldo() {
        return saldo;
    }

    public List<Transaccion> getHistorial() {
        return historial;
    }
}
