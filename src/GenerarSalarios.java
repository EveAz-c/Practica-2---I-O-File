import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Random;

public class GenerarSalarios {
    public static void main(String[] args) {
        String[] nombres = {
                "Carlos", "Ana", "Luis", "Marta", "Jorge", "Lucía", "Pedro", "Sofía",
                "Andrés", "Carolina", "Diego", "Valentina", "Fernando", "Isabel",
                "Ricardo", "Gabriela", "Santiago", "Patricia", "Javier", "Adriana",
                "Miguel", "Laura", "Alejandro", "Elena", "Manuel", "Rosa", "David", "Claudia",
                "José", "María", "Francisco", "Carmen", "Antonio", "Teresa", "Jesús", "Paula",
                "Rafael", "Mónica", "Ángel", "Silvia", "Juan", "Cristina", "Vicente", "Nuria",
                "Pablo", "Raquel", "Sergio", "Verónica", "Guillermo", "Beatriz"
        };

        String[] apellidos = {
                "García", "Martínez", "López", "González", "Rodríguez", "Pérez",
                "Sánchez", "Ramírez", "Torres", "Flores", "Rivera", "Gómez",
                "Díaz", "Reyes", "Cruz", "Morales", "Ortiz", "Ruiz", "Chávez", "Jiménez",
                "Vargas", "Castro", "Gutiérrez", "Mendoza", "Herrera", "Rojas", "Aguilar",
                "Cortés", "Guerrero", "Ortega", "Carrillo", "Luna", "Delgado", "Vega",
                "Paredes", "Salazar", "Castillo", "Gil", "Navarro", "Molina", "Ríos",
                "Campos", "Núñez", "Cordero", "Fuentes", "Ramos", "Soto", "Silva", "Vásquez"
        };

        final double[][] RANGOS_SALARIO = {
                {50000, 80000},   /*asistente*/
                {60000, 110000},  /*asociado*/
                {75000, 130000}  /*titular*/
        };
        final String[] NOMBRES_RANGO = {"asistente", "asociado", "titular"};

        Random rand = new Random();

        try (PrintWriter writer = new PrintWriter(new FileWriter("salarios.txt"))) {
            for (int i = 0; i < 1000; i++) {
                String nombre = nombres[rand.nextInt(nombres.length)];
                String apellido = apellidos[rand.nextInt(apellidos.length)];

                int indiceRango = rand.nextInt(3);
                String rango = NOMBRES_RANGO[indiceRango];

                double minSalario = RANGOS_SALARIO[indiceRango][0];
                double maxSalario = RANGOS_SALARIO[indiceRango][1];

                double salario = minSalario + (maxSalario - minSalario) * rand.nextDouble();

                writer.printf("%s %s %s %.2f%n", nombre, apellido, rango, salario);
            }

            System.out.println("Archivo 'salarios.txt' creado");
        } catch (IOException e) {
            System.err.println("Error al crear el archivo: " + e.getMessage());
        }
    }
}
