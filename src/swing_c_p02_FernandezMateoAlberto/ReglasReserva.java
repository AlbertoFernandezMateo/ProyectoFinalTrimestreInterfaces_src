package swing_c_p02_FernandezMateoAlberto;

import java.util.Calendar;
import java.util.Date;

public class ReglasReserva {

    public static Date inicioDia(Date fecha) {
        if (fecha == null) {
            return null;
        }
        Calendar cal = Calendar.getInstance();
        cal.setTime(fecha);
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        return cal.getTime();
    }

    public static Date sumarDias(Date fecha, int dias) {
        if (fecha == null) {
            return null;
        }
        Calendar cal = Calendar.getInstance();
        cal.setTime(inicioDia(fecha));
        cal.add(Calendar.DAY_OF_MONTH, dias);
        return cal.getTime();
    }

    public static boolean esTelefonoValido(String telefono) {
        if (telefono == null) {
            return false;
        }
        String limpio = telefono.trim();
        return limpio.matches("[0-9]{9}");
    }

    public static boolean esDniValido(String dni) {
        if (dni == null) {
            return false;
        }
        String limpio = dni.trim();
        return limpio.matches("[0-9]{8}[A-Za-z]");
    }

    public static boolean sonFechasValidas(Date entrada, Date salida) {
        if (entrada == null || salida == null) {
            return false;
        }
        Date hoy = inicioDia(new Date());
        Date fEntrada = inicioDia(entrada);
        Date fSalida = inicioDia(salida);

        if (fEntrada.before(hoy)) {
            return false;
        }
        if (!fSalida.after(fEntrada)) {
            return false;
        }
        return true;
    }

    public static int calcularNoches(Date entrada, Date salida) {
        if (!sonFechasValidas(entrada, salida)) {
            return 0;
        }
        Date actual = inicioDia(entrada);
        Date fin = inicioDia(salida);
        int noches = 0;

        while (actual.before(fin)) {
            actual = sumarDias(actual, 1);
            noches = noches + 1;
        }
        return noches;
    }

    public static boolean esEdadNinoValida(int edad) {
        return edad >= 0 && edad <= 14;
    }

    public static String obtenerExtraPorEdad(int edad) {
        if (edad >= 0 && edad <= 3) {
            return "cuna";
        } else if (edad >= 4 && edad <= 10) {
            return "cama supletoria pequeña";
        } else if (edad >= 11 && edad <= 14) {
            return "cama supletoria normal";
        } else {
            return "";
        }
    }

    public static int tarifaHabitacion(String tipo) {
        if (tipo == null) {
            return 50;
        }
        if (tipo.equals("Doble")) {
            return 75;
        } else if (tipo.equals("Suite")) {
            return 125;
        } else {
            return 50;
        }
    }

    public static int calcularImporte(String tipoHabitacion, int numHabitaciones, boolean conNinos, int noches) {
        if (noches <= 0) {
            return 0;
        }
        int precioHabitacion = tarifaHabitacion(tipoHabitacion);
        int totalHabitaciones = precioHabitacion * numHabitaciones;
        int suplementoNinos = 0;
        if (conNinos) {
            suplementoNinos = 20;
        }
        return (totalHabitaciones + suplementoNinos) * noches;
    }
}