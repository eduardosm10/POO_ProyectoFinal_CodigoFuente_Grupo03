package poo.constructora;

import poo.constructora.modelo.Fecha;
import poo.constructora.modelo.Utilidades;

/** Pruebas de regresión de las operaciones auxiliares simplificadas. */
public class PruebasValidaciones {
    private static int aprobadas;
    private static void comprobar(String nombre, boolean condicion) {
        if (!condicion) throw new AssertionError(nombre);
        System.out.println("PASS | " + nombre);
        aprobadas++;
    }
    public static void main(String[] args) {
        comprobar("DNI: acepta ocho dígitos y cero inicial", Utilidades.soloDigitos("01234567", 8));
        comprobar("DNI: rechaza letras", !Utilidades.soloDigitos("0123A567", 8));
        comprobar("DNI: rechaza longitud incorrecta", !Utilidades.soloDigitos("1234567", 8));
        comprobar("RUC: once dígitos", Utilidades.soloDigitos("20123456789", 11));
        comprobar("RUC: rechaza símbolos", !Utilidades.soloDigitos("2012345678-", 11));
        comprobar("Correo válido", Utilidades.correoValido("cliente@correo.com"));
        comprobar("Correo: rechaza dos arrobas", !Utilidades.correoValido("a@@correo.com"));
        comprobar("Correo: exige dominio y extensión", !Utilidades.correoValido("a@correo") && !Utilidades.correoValido("a@.com"));
        comprobar("Correo: rechaza espacios", !Utilidades.correoValido("a b@correo.com"));
        comprobar("Fecha: formato válido y ceros", Fecha.desdeTexto("2028-02-09").toString().equals("2028-02-09"));
        comprobar("Fecha: formato inválido", !Utilidades.fechaValidaFormato("2028/02/09"));
        comprobar("Fecha bisiesta", Fecha.desdeTexto("2028-02-29").sumarDias(1).toString().equals("2028-03-01"));
        comprobar("Número finito: cero y números ordinarios", Utilidades.numeroFinito(0) && Utilidades.numeroFinito(20.5));
        comprobar("Número: rechaza NaN e infinito", !Utilidades.numeroFinito(Double.NaN) && !Utilidades.numeroFinito(Double.POSITIVE_INFINITY) && !Utilidades.numeroFinito(Double.NEGATIVE_INFINITY));
        comprobar("Correlativo con ceros", Utilidades.digitos(12, 6).equals("000012"));
        comprobar("Importe con dos decimales", Utilidades.decimales(12.5).equals("12.50"));
        comprobar("Importe negativo", Utilidades.decimales(-12.05).equals("-12.05"));
        String[] codigos = Utilidades.separarCodigos("ADD-01, ADD-01,ADD-02");
        comprobar("Códigos: conserva cantidad y repeticiones", codigos.length == 3 && codigos[0].equals("ADD-01") && codigos[1].trim().equals("ADD-01") && codigos[2].equals("ADD-02"));
        System.out.println("TOTAL: " + aprobadas + " comprobaciones auxiliares aprobadas.");
    }
}
