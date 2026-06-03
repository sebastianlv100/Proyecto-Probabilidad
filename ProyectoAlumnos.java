import java.util.Random;
import java.util.Arrays;

class Calificaciones {

    public static void main(String[] args) {

        Random random = new Random();

        int poblacion = 200;

        int[] calificaciones = new int[poblacion];

        // Generar calificaciones aleatorias
        for (int i = 0; i < poblacion; i++) {
            calificaciones[i] = random.nextInt(101);
        }

        System.out.println("Calificaciones generadas:\n");

        for (int i = 0; i < poblacion; i++) {
            System.out.println("Alumno " + (i + 1) + ": " + calificaciones[i]);
        }

        // ----- MEDIA (PROMEDIO) -----
        double suma = 0;

        for (int i = 0; i < poblacion; i++) {
            suma += calificaciones[i];
        }

        double media = suma / poblacion;

        // ----- MEDIANA -----
        Arrays.sort(calificaciones);

        double mediana;

        if (poblacion % 2 == 0) {
            mediana = (calificaciones[poblacion/2 - 1] + calificaciones[poblacion/2]) / 2.0;
        } else {
            mediana = calificaciones[poblacion/2];
        }

        // ----- MODA -----
        int moda = calificaciones[0];
        int maxFrecuencia = 1;

        for (int i = 0; i < poblacion; i++) {

            int contador = 0;

            for (int j = 0; j < poblacion; j++) {
                if (calificaciones[i] == calificaciones[j]) {
                    contador++;
                }
            }

            if (contador > maxFrecuencia) {
                maxFrecuencia = contador;
                moda = calificaciones[i];
            }
        }

        // ----- RANGO -----
        int rango = calificaciones[poblacion - 1] - calificaciones[0];

        // ----- VARIANZA -----
        double sumaVarianza = 0;

        for (int i = 0; i < poblacion; i++) {
            sumaVarianza += Math.pow(calificaciones[i] - media, 2);
        }

        double varianza = sumaVarianza / poblacion;

        // ----- DESVIACIÓN ESTÁNDAR -----
        double desviacion = Math.sqrt(varianza);

        // Mostrar resultados
        System.out.println("\n----- RESULTADOS ESTADISTICOS -----");

        System.out.println("Media: " + media);
        System.out.println("Mediana: " + mediana);
        System.out.println("Moda: " + moda);
        System.out.println("Rango: " + rango);
        System.out.println("Varianza: " + varianza);
        System.out.println("Desviacion estandar: " + desviacion);
    }
}