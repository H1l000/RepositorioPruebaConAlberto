import java.io.*;
import java.util.*;

public class ElPrincipal {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion = 0;
        do {
            try {
                System.out.println("""
                                --- PRÁCTICA 2 ---
                        1. Ejercicio 1
                        2. Ejercicio 2
                        3. Ejercicio 3
                        0. Salir""");
                opcion = sc.nextInt();
                sc.nextLine();
            } catch (InputMismatchException ex) {
                System.out.println("Valor introducido incorrecto");
                ex.printStackTrace();
            }
            switch (opcion) {
                case 1 -> e1();
                case 2 -> creaAlum(leeListaAlum());
                case 3 -> {
                    try {
                        e3(lectura());
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
            }

        } while (opcion != 0);
    }


    public static void e1() {
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        String linea;

        try (BufferedReader br = new BufferedReader(new FileReader("Documentos/numeros.txt"))) {
            while ((linea = br.readLine()) != null) {
                int numero = Integer.parseInt(linea);
                if (numero > max) {
                    max = numero;
                }
                if (numero < min) {
                    min = numero;
                }
            }
            System.out.println("Valor maximo : " + max);
            System.out.println("Valor minimo : " + min);
        } catch (FileNotFoundException e) {
            System.out.println("Archivo no encontrado: " + e.getMessage());
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
    /*public static void e2() {
        ArrayList<Alumno> alumnos = new ArrayList<>();


        try (BufferedReader br = new BufferedReader(new FileReader("Documentos/alumnos_notas.txt"))) {
            String linea = "";
            ArrayList<Integer> notas;
            while (br.readLine() != null) {
                linea = br.readLine();
                notas = new ArrayList<>();
                String[] lineaDividida = linea.split("\\s+");

                String nombre = lineaDividida[0];
                String apellido = lineaDividida[1];

                for (int i = 2; i < lineaDividida.length; i++) {
                    int numero = Integer.parseInt(lineaDividida[i]);
                    notas.add(numero);
                }


                Alumno a = new Alumno(nombre, apellido, notas);
                alumnos.add(a);
            }
            //Para calcular la media, la nota más alta y la más baja lo haré en el archivo Alumno

            for (int i = 0; i < 10; i++) {
                Alumno alumnoActual = alumnos.get(i);
                ArrayList<Integer> notitas = alumnoActual.getNotas();

                int notaAlta = Alumno.calcularNotaAlta(notitas);
                int notaBaja = Alumno.calcularNotaBaja(notitas);
                double media = Alumno.calcularMedia(notitas);

                System.out.println("La nota más alta del alumno: " + alumnoActual.getNombre() + ", " + alumnoActual.getApellido() + " es " + notaAlta);
                System.out.println("La nota más baja del alumno: " + alumnoActual.getNombre() + ", " + alumnoActual.getApellido() + " es " + notaBaja);
                System.out.println("La nota media del alumno: " + alumnoActual.getNombre() + ", " + alumnoActual.getApellido() + " es " + media);
            }

        } catch (FileNotFoundException e) {
            System.out.println("Archivo no encontrado: " + e.getMessage());
        } catch (IOException | IndexOutOfBoundsException ex) {
            ex.printStackTrace();
        }
    }*/


    public static ArrayList<String> leeListaAlum() {
        String linea;
        ArrayList<String> listaAlum = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader("Documentos/alumnos_notas.txt"))) {
            while ((linea = br.readLine()) != null) {
                listaAlum.add(linea);
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return listaAlum;
    }


    public static void creaAlum(ArrayList<String> listaAlum) {

        //Primera parte. OBJETIVO: GUARDAR CADA ALUMNO EN EL ARRAY Alumno arrayAlu

        Alumno alu;
        ArrayList<Alumno> arrayAlu = new ArrayList<>();


        for (int i = 0; i < listaAlum.size(); i++) {
            String[] descomponDatos = listaAlum.get(i).split("\\s+");
            ArrayList<Integer> guardaNotas = new ArrayList<>();
            for (int j = 2; j < descomponDatos.length; j++) {
                int notaExam = Integer.parseInt(descomponDatos[j]);
                guardaNotas.add(notaExam);
            }
            alu = new Alumno(descomponDatos[0], descomponDatos[1], guardaNotas);
            arrayAlu.add(alu);
        }


        for(int i=0; i<arrayAlu.size(); i++){
            System.out.println(arrayAlu.get(i).getNombre() + " " +
                    arrayAlu.get(i).getApellido() +" "
                    + arrayAlu.get(i).calcularMedia());
        }

        //Segunda parte, lo más complicado:

        ArrayList <Alumno> arrayOrdenado=new ArrayList<>();
        int contador=0, stopWhile=arrayAlu.size(), posArray=-1;
        double maxNotaMedia= Double.MIN_VALUE;

        while(contador!=stopWhile) {
            for (int i = 0; i < arrayAlu.size(); i++) {
                if (arrayAlu.get(i).calcularMedia()>=maxNotaMedia){
                    maxNotaMedia=arrayAlu.get(i).calcularMedia();
                    posArray=i;
                }
            }

            //Lo más retorcido:

            Alumno copiaAlu;
            copiaAlu = new Alumno(arrayAlu.get(posArray).getNombre(), arrayAlu.get(posArray).getApellido(),
                    arrayAlu.get(posArray).getNotas());
            arrayOrdenado.add(copiaAlu);
            arrayAlu.remove(posArray);
            maxNotaMedia= Double.MIN_VALUE;
            contador++;
        }
        for (Alumno alumno : arrayOrdenado) {
            System.out.println(alumno.toString());
        }
    }




    public static void e3(ArrayList<String> listado) throws IOException {
        try {
            System.out.println("Introduce un nuevo nombre a para el archivo ordenado: ");
            String B = sc.nextLine();
            File archivo = new File("Documentos/" + B);


            if (archivo.exists()) {
                archivo = new File("Documentos/" + B + "nuevo");
            } else {
                Collections.sort(listado);
                BufferedWriter brEscritura = new BufferedWriter(new FileWriter(archivo));


                for (String s : listado) {
                    brEscritura.write(s + "\n");
                }
                brEscritura.close();
            }
        } catch (NullPointerException | NoSuchElementException |
                 IllegalStateException | IOException ex) {
            System.err.println("Error creando el fichero");
            ex.printStackTrace();
        }
    }

    public static ArrayList<String> lectura() {
        try {
            System.out.println("Introduce un archivo a ordenar (A): ");
            String A = sc.nextLine();
            File laLectura = new File("Documentos/" + A);
            if (laLectura.exists()) {
                String linea;
                ArrayList<String> lista = new ArrayList<>();
                BufferedReader buffer = new BufferedReader(new FileReader(laLectura));
                while ((linea = buffer.readLine()) != null) {
                    lista.add(linea);
                }
                buffer.close();
                return lista;
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

}






