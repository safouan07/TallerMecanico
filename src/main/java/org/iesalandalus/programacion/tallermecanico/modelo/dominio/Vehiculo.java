package org.iesalandalus.programacion.tallermecanico.modelo.dominio;


import java.util.Objects;
import java.util.regex.Pattern;

public record Vehiculo(String marca, String modelo, String matricula) {
    private static final String MARCA_REGEX = "^(Seat|Land Rover|KIA|Rolls-Royce|SsangYong)$";
    private static final String MODELO_REGEX = "\\S+";
    private static final String MATRICULA_REGEX = "^\\d{4}[A-Z]{3}$";

    public Vehiculo{
        validarMarca(marca);
        validarMatricula(matricula);
        validarModelo(modelo);
    }


    private void validarMarca(String marca)  {
        Objects.requireNonNull(marca,"la marca no puede ser nula.");
        if (!Pattern.matches(MARCA_REGEX, marca)) {
            throw new IllegalArgumentException("Marca inválida");
        }
    }

    private void validarModelo(String modelo)  {
        Objects.requireNonNull(modelo,"el modelo no puede ser nulo.");
        if (!Pattern.matches(MODELO_REGEX, modelo)) {
            throw new IllegalArgumentException("Modelo vacío");
        }
    }

    private void validarMatricula(String matricula) {
        Objects.requireNonNull(matricula, "la matricula no puede ser nula.");
        if (!Pattern.matches(MATRICULA_REGEX, matricula)) {
            throw new IllegalArgumentException("Matrícula inválida");
        }
    }
    public static Vehiculo get(String matricula){
        return new Vehiculo("audi", "a3", matricula);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Vehiculo v)) return false;
        return Objects.equals(matricula , v.matricula);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(matricula);
    }

    @Override
    public String toString() {
        return String.format("%s %s - %s", marca, modelo, matricula);
    }
}
