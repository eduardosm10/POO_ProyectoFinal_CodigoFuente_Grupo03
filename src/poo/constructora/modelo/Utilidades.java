package poo.constructora.modelo;

/** Operaciones auxiliares con tipos primitivos, cadenas, condicionales y ciclos. */
public class Utilidades {
    public static boolean soloDigitos(String texto, int cantidad) {
        if (texto == null || texto.length() != cantidad) return false;
        for (int i = 0; i < texto.length(); i++) {
            char caracter = texto.charAt(i);
            if (caracter < '0' || caracter > '9') return false;
        }
        return true;
    }

    public static boolean correoValido(String correo) {
        if (correo == null) return false;
        int arroba = -1;
        int punto = -1;
        for (int i = 0; i < correo.length(); i++) {
            char caracter = correo.charAt(i);
            if (caracter == ' ' || caracter == '\t' || caracter == '\n' || caracter == '\r') return false;
            if (caracter == '@') {
                if (arroba != -1) return false;
                arroba = i;
            } else if (caracter == '.' && arroba >= 0 && i > arroba + 1) {
                punto = i;
            }
        }
        return arroba > 0 && punto > arroba + 1 && punto < correo.length() - 1;
    }

    public static boolean fechaValidaFormato(String texto) {
        if (texto == null || texto.length() != 10) return false;
        for (int i = 0; i < 10; i++) {
            char caracter = texto.charAt(i);
            if (i == 4 || i == 7) {
                if (caracter != '-') return false;
            } else if (caracter < '0' || caracter > '9') return false;
        }
        return true;
    }

    public static String[] separarCodigos(String texto) {
        // Primero contamos las comas para dimensionar el arreglo.
        int cantidad = 1;
        for (int i = 0; i < texto.length(); i++) {
            if (texto.charAt(i) == ',') cantidad++;
        }
        String[] partes = new String[cantidad];
        int posicion = 0;
        partes[posicion] = "";
        for (int i = 0; i < texto.length(); i++) {
            char caracter = texto.charAt(i);
            if (caracter == ',') {
                posicion++;
                partes[posicion] = "";
            } else {
                partes[posicion] += caracter;
            }
        }
        return partes;
    }

    public static boolean numeroFinito(double numero) {
        // Las comparaciones también descartan NaN e infinito.
        return numero >= -Double.MAX_VALUE && numero <= Double.MAX_VALUE;
    }

    public static String digitos(int numero, int cantidad) {
        String texto = "" + numero;
        while (texto.length() < cantidad) texto = "0" + texto;
        return texto;
    }

    public static String decimales(double numero) {
        // Solo formato de presentación; la lógica monetaria no cambia.
        double valor = numero;
        if (valor < 0) valor = -valor;
        long centimos = Math.round(valor * 100);
        long entero = centimos / 100;
        int fraccion = (int)(centimos % 100);
        String resultado = entero + "." + digitos(fraccion, 2);
        if (numero < 0) resultado = "-" + resultado;
        return resultado;
    }
}
