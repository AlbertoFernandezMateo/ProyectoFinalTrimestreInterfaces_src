package swing_c_p02_FernandezMateoAlberto;

import java.util.Calendar;
import java.util.Date;

public class ReglasReserva {

    public static final double PRECIO_SIMPLE = 50.0;
    public static final double PRECIO_DOBLE = 75.0;
    public static final double PRECIO_SUITE = 125.0;
    public static final double SUPLEMENTO_NINO = 20.0;
    private static final String LETRAS = "TRWAGMYFPDXBNJZSQVHLCKE";

    public static boolean validarDni(String dni) {
        if (dni == null || dni.length() != 9) {
            return false;
        }
        String nums = dni.substring(0, 8);
        char letra = Character.toUpperCase(dni.charAt(8));
        for (int i = 0; i < 8; i++) {
            if (!Character.isDigit(nums.charAt(i))) {
                return false;
            }
        }
        int numero = Integer.parseInt(nums);
        return letra == LETRAS.charAt(numero % 23);
    }

    public static boolean validarTelefono(String tel) {
        if (tel == null || tel.length() != 9) {
            return false;
        }
        for (int i = 0; i < 9; i++) {
            if (!Character.isDigit(tel.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static long calcularNoches(Date entrada, Date salida) {
        if (entrada == null || salida == null) {
            return 0;
        }
        Calendar cEntrada = limpiarHora(entrada);
        Calendar cSalida = limpiarHora(salida);
        if (!cSalida.after(cEntrada)) {
            return 0;
        }
        long noches = 0;
        while (cEntrada.before(cSalida)) {
            cEntrada.add(Calendar.DAY_OF_MONTH, 1);
            noches++;
        }
        return noches;
    }

    private static Calendar limpiarHora(Date fecha) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(fecha);
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        return cal;
    }

    public static double obtenerPrecio(String tipo) {
        if ("Doble".equalsIgnoreCase(tipo)) {
            return PRECIO_DOBLE;
        } else if ("Suite".equalsIgnoreCase(tipo)) {
            return PRECIO_SUITE;
        }
        return PRECIO_SIMPLE;
    }

    public static String obtenerExtraNino(int edad) {
        if (edad >= 0 && edad <= 3) {
            return "Cuna (0-3 años)";
        } else if (edad >= 4 && edad <= 10) {
            return "Cama supletoria pequeña (4-10 años)";
        } else {
            return "Cama supletoria normal (11-14 años)";
        }
    }

    public static double calcularImporte(String tipo, int numHabitaciones, long noches, boolean conNinos) {
        double total = obtenerPrecio(tipo) * numHabitaciones * noches;
        if (conNinos) {
            total += SUPLEMENTO_NINO;
        }
        return total;
    }
}