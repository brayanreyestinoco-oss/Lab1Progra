import java.util.ArrayList;

class Estudiante {
    private String nombre;
    private int edad;
    private Double nota;
    private static int totalEstudiantes = 0;

    public Estudiante(String nombre, int edad, Double nota) {
        this.nombre = nombre;
        this.edad = edad;
        this.nota = nota;
        totalEstudiantes++;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public Double getNota() {
        return nota;
    }

    public static int getTotalEstudiantes() {
        return totalEstudiantes;
    }
}

public class Main {
    public static void main(String[] args) {
        ArrayList<Estudiante> lista = new ArrayList<>();

        lista.add(new Estudiante("Ana", 20, 85.5));
        lista.add(new Estudiante("Carlos", 22, 90.0));
        lista.add(new Estudiante("María", 21, 78.5));

        double suma = 0;

        for (Estudiante e : lista) {
            suma += e.getNota();
        }

        double promedio = suma / lista.size();

        System.out.println("Promedio: " + promedio);
        System.out.println("Total de estudiantes: " + Estudiante.getTotalEstudiantes());
    }
}
/*
Preguntas ********************************************************
1. Debe ser estatico para que JVM lo ejecute apenas inicie el programa y ademas si no fuera static JVM  no podria encontrar una entrada  valida
2. Debido a que funciona de manera mas dinamica haciendose mas grande o mas pequeña ella misma , su ventaja radica en que no es limitada en el sentido de tamaño porque no tiene uno fijo y podemos crear mas metodos
3. Los atributos de Estudiante (Nombre,edad,nota) se alamcenan en el Heap ya que fueron creados con new pero para que existan deben tener una referencia la cual se almacena en el stack si es una variable local
 ********************************************************
 Retos Extra
 1. Debe ser static porque es un elemento numerico que se comparte entre clases, si no fuera todos tendrian su contador individual que empezaria desde ejemplo 0 y no seria el contador real, ademas lo de  "pertenece a la clase y no al objeto" significa que el mismo atributo sirve en toda la clase y todos los objetos no solo dentro de un objeto
 2. Porque java lo convierte automaticamente entre double y Double con autoboxing, ahora tiene referencia  en Double y ahora puede vivir en el heap de estudiante y Double, antes solo estaba almacenado solo el el objeto, no afecta ya que java lo hace automatico ,En sumas java no crea objetos extra de Double en cada suma ya que este se creo al asignar la calificacion a cada estudiante, el double cuando se necesita hacer calculos y necesita rendimiento pero el Double es cuando se necesita crear un objetos nulo
 */


