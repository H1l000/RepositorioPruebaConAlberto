import java.util.ArrayList;

public class Alumno {
    private String nombre;
    private String apellido;
    private ArrayList<Integer> notas;

    public Alumno(String nombre, String apellido, ArrayList<Integer> notas) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.notas = notas;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public ArrayList<Integer> getNotas() {
        return notas;
    }

    public void setNotas(ArrayList<Integer> notas) {
        this.notas = notas;
    }

    public static int calcularNotaAlta(ArrayList<Integer> notas) {
        int max = Integer.MIN_VALUE;
        for (int nota : notas) {
            if (nota > max) {
                max = nota;
            }
        }
        return max;
    }

    public static int calcularNotaBaja(ArrayList<Integer> notas) {
        int min = Integer.MAX_VALUE;
        for (int nota : notas) {
            if (nota < min) {
                min = nota;
            }
        }
        return min;
    }

    public double calcularMedia() {
        double sumaNotas=0, resultado;

        for(int i=0; i<this.notas.size(); i++){
            sumaNotas+=this.notas.get(i);
        }
        resultado =sumaNotas/this.notas.size();
        return resultado;
    }

    @Override
    public String toString() {
        return "El alumno: " + this.nombre + " " +
                this.apellido+ " tiene una nota media de: " + calcularMedia() ;
    }
}