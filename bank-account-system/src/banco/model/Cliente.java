package banco.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Cliente {

    // Definiendo los atributos principales
    private String nombre;
    private String apellido;
    private String email;
    private String telefono;
    private List<CuentaBancaria> cuentas = new ArrayList<>();
    private String password;

    // Constructor
    public Cliente(String nombre, String apellido, String email, String telefono, String password) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
        this.telefono = telefono;
        this.password = password;
    }

    public void agregarCuenta(CuentaBancaria cuenta) {
        cuentas.add(cuenta);
    }

    // getters
    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getEmail() {
        return email;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getPassword(){
        return password;
    }

    public List<CuentaBancaria> getCuentas() {
        return cuentas;
    }

}
