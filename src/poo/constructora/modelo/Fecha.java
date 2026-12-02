package poo.constructora.modelo;

import java.util.Date;

/** Fecha del proyecto: cálculos propios con enteros, condicionales y ciclos. */
public class Fecha {
    private int dia;
    private int mes;
    private int anio;

    public Fecha(int dia, int mes, int anio) {
        if (anio < 1 || anio > 9999 || mes < 1 || mes > 12
                || dia < 1 || dia > diasDelMes(mes, anio)) {
            throw new IllegalArgumentException("Fecha inválida (AAAA-MM-DD)");
        }
        this.dia = dia;
        this.mes = mes;
        this.anio = anio;
    }

    public int getDia() { return dia; }
    public int getMes() { return mes; }
    public int getAnio() { return anio; }

    public static boolean esBisiesto(int anio) {
        return anio % 400 == 0 || (anio % 4 == 0 && anio % 100 != 0);
    }

    private static int diasDelMes(int mes, int anio) {
        int[] dias = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        if (mes == 2 && esBisiesto(anio)) return 29;
        return dias[mes - 1];
    }

    public static Fecha hoy() {
        // Date aparece en la semana 10. Solo se consulta el reloj del equipo.
        // Los cálculos de calendario se realizan en esta clase.
        Date actual = new Date();
        return new Fecha(actual.getDate(), actual.getMonth() + 1, actual.getYear() + 1900);
    }

    public static Fecha desdeTexto(String texto) {
        if (texto == null || !Utilidades.fechaValidaFormato(texto.trim())) {
            throw new IllegalArgumentException("Ingrese la fecha en formato AAAA-MM-DD");
        }
        texto = texto.trim();
        int anio = Integer.parseInt(texto.substring(0, 4));
        int mes = Integer.parseInt(texto.substring(5, 7));
        int dia = Integer.parseInt(texto.substring(8, 10));
        return new Fecha(dia, mes, anio);
    }

    private int diasAcumulados() {
        int anteriores = anio - 1;
        int total = anteriores * 365 + anteriores / 4 - anteriores / 100 + anteriores / 400;
        for (int i = 1; i < mes; i++) total += diasDelMes(i, anio);
        return total + dia;
    }

    public int diasDesde(Fecha otra) {
        return diasAcumulados() - otra.diasAcumulados();
    }

    public boolean esAnterior(Fecha otra) { return diasDesde(otra) < 0; }
    public boolean esPosterior(Fecha otra) { return diasDesde(otra) > 0; }

    public Fecha sumarDias(int cantidad) {
        int d = dia, m = mes, a = anio;
        while (cantidad > 0) {
            d++;
            if (d > diasDelMes(m, a)) {
                d = 1;
                m++;
                if (m > 12) { m = 1; a++; }
            }
            cantidad--;
        }
        while (cantidad < 0) {
            d--;
            if (d == 0) {
                m--;
                if (m == 0) { m = 12; a--; }
                d = diasDelMes(m, a);
            }
            cantidad++;
        }
        return new Fecha(d, m, a);
    }

    public Fecha sumarMeses(int cantidad) {
        int a = anio, m = mes + cantidad;
        while (m > 12) { m -= 12; a++; }
        while (m < 1) { m += 12; a--; }
        return new Fecha(Math.min(dia, diasDelMes(m, a)), m, a);
    }

    public Fecha sumarAnios(int cantidad) { return sumarMeses(cantidad * 12); }

    @Override
    public String toString() {
        return (Utilidades.digitos(anio, 4) + "-" + Utilidades.digitos(mes, 2) + "-" + Utilidades.digitos(dia, 2));
    }
}
