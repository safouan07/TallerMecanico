package org.iesalandalus.programacion.tallermecanico.modelo.dominio;

import org.iesalandalus.programacion.tallermecanico.modelo.TallerMecanicoExcepcion;

import java.util.Objects;
import java.util.regex.Pattern;

public class Cliente {
    private static final String ER_NOMBRE = "^[A-Z][a-z]+(?: [A-Z][a-z]+)*$";
    private static final String ER_DNI = "\\d{8}[TRWAGMYFPDXBNJZSQVHLCKE]";
    private static final String ER_TELEFONO = "\\d{9}";

    private String nombre;
    private String dni;
    private String telefono;

    public Cliente(String nombre, String dni, String telefono) throws TallerMecanicoExcepcion {
        Objects.requireNonNull(nombre,"el nombre no puede ser nulo");
        Objects.requireNonNull(dni,"el dni no puede ser nulo");
        Objects.requireNonNull(telefono, "el telefono no puede ser nulo");
        setNombre(nombre);
        setDni(dni);
        setTelefono(telefono);
    }


    public Cliente(Cliente cliente) throws TallerMecanicoExcepcion {
        this(cliente.nombre, cliente.dni, cliente.telefono);
    }

    public String getNombre() {
        return nombre; }

    public void setNombre(String nombre) throws TallerMecanicoExcepcion {
        if (nombre == null || nombre.trim().isEmpty() || !Pattern.matches(ER_NOMBRE, nombre.trim())) {
            throw new TallerMecanicoExcepcion("Nombre inválido");
        }
        this.nombre = nombre.trim();
    }

    public String getDni() {
        return dni; }

    private void setDni(String dni) throws TallerMecanicoExcepcion {
        if (dni == null || !Pattern.matches(ER_DNI, dni)) {
            throw new TallerMecanicoExcepcion("DNI inválido");
        }
        int num = Integer.parseInt(dni.substring(0, 8));
        char letraCorrecta = "TRWAGMYFPDXBNJZSQVHLCKE".charAt(num % 23);
        if (dni.charAt(8) != letraCorrecta) {
            throw new TallerMecanicoExcepcion("Letra DNI incorrecta");
        }
        this.dni = dni;
    }
    private static void comprobarLetraDni(String dni) throws TallerMecanicoExcepcion {
        if (dni == null || !Pattern.matches(ER_DNI, dni)) {
            throw new TallerMecanicoExcepcion("Formato DNI inválido");
        }

        int numero = Integer.parseInt(dni.substring(0, 8));
        char letraCalculada = "TRWAGMYFPDXBNJZSQVHLCKE".charAt(numero % 23);

        if (dni.charAt(8) != letraCalculada) {
            throw new TallerMecanicoExcepcion("Letra del DNI incorrecta");
        }
    }

    public String getTelefono() {
        return telefono; }

    public void setTelefono(String telefono) throws TallerMecanicoExcepcion {
        if (telefono == null || !Pattern.matches(ER_TELEFONO, telefono)) {
            throw new TallerMecanicoExcepcion("Teléfono inválido");
        }
        this.telefono = telefono;
    }


    public static Cliente get(String dni) throws TallerMecanicoExcepcion {
        return new Cliente("Nombre Genérico", dni, "000000000");
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Cliente cliente = (Cliente) o;
        return dni.equals(cliente.dni);
    }

    @Override
    public int hashCode() {
        return dni.hashCode();
    }

    @Override
    public String toString() {
        return String.format("Cliente{nombre='%s', dni='%s', telefono='%s'}",
                nombre, dni, telefono);
    }
}
