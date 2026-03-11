package org.iesalandalus.programacion.tallermecanico.modelo.dominio;

import org.iesalandalus.programacion.tallermecanico.modelo.TallerMecanicoExcepcion;

import java.util.Objects;
import java.util.regex.Pattern;

public class Cliente {
    private static final String ER_NOMBRE = "^([A-ZÁÉÍÓÚÜÑ][a-záéíóúüñ]+(?: [A-ZÁÉÍÓÚÜÑ][a-záéíóúüñ]+)*)$";
    private static final String ER_DNI = "d{8}[TRWAGMYFPDXBNJZSQVHLCKE]$";
    private static final String ER_TELEFONO = "^[6-7]\\d{8}$";
    private String nombre;
    private String dni;
    private String telefono;

    public Cliente(String nombre, String dni, String telefono) throws TallerMecanicoExcepcion {
        this.nombre = Objects.requireNonNull(nombre, "nombre no puede ser nulo");
        this.dni = Objects.requireNonNull(dni, "dni no puede ser nulo");
        this.telefono = Objects.requireNonNull(telefono, "telefono no puede ser nulo");
    }

    public Cliente(Cliente cliente) throws TallerMecanicoExcepcion {
        this(cliente.dni, cliente.nombre, cliente.telefono);
    }
   public String getNombre(){
        return nombre;
   }
    public void setNombre(String nombre) throws TallerMecanicoExcepcion {
        if (!Pattern.matches(ER_NOMBRE, nombre)) {
            throw new TallerMecanicoExcepcion("Nombre inválido");
        }
        this.nombre = nombre;
    }
     public String getDni(){
        return dni;
    }
    private void setDni(String dni) throws TallerMecanicoExcepcion {
        if (!Pattern.matches(ER_DNI, dni) || !comprobarLetraDni(dni)) {
            throw new TallerMecanicoExcepcion("DNI inválido");
        }
        this.dni = dni;
    }
    private static boolean comprobarLetraDni(String dni) {
        if (dni == null || !Pattern.matches(ER_DNI, dni)) {
            return false;
        }
        int numero = Integer.parseInt(dni.substring(0, 8));
        String letras = "TRWAGMYFPDXBNJZSQVHLCKE";
        return dni.charAt(8) == letras.charAt(numero % 23);
    }

    public String getTelefono(){
        return telefono;
     }
    public void setTelefono(String telefono) throws TallerMecanicoExcepcion {
        if (!Pattern.matches(ER_TELEFONO, telefono)) {
            throw new TallerMecanicoExcepcion("Teléfono inválido");
        }
        this.telefono = telefono;
    }
    public static Cliente getCliente(String dni) throws TallerMecanicoExcepcion {
        if (!comprobarLetraDni(dni)) {
            throw new TallerMecanicoExcepcion("DNI inválido: " + dni);
        }
        return new Cliente("Nombre Por Defecto", dni, "600000000");
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Cliente)) return false;
        return dni.equals(((Cliente) obj).dni);
    }

    @Override
    public int hashCode() {
        return dni.hashCode();
    }

    @Override
    public String toString() {
        return String.format("Cliente{nombre='%s', dni='%s', telefono='%s'}", nombre, dni, telefono);
    }
   }

