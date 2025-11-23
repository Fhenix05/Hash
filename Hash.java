import java.io.*;
import java.util.*;

public class Hash {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingresa la ruta del archivo de texto a ordenar: ");
        String rutaEntrada = sc.nextLine();

        System.out.print("Ingresa la ruta donde se guardará el archivo ordenado: ");
        String rutaSalida = sc.nextLine();

        HashMap<String, Integer> tabla = new HashMap<>();

        try {
            BufferedReader br = new BufferedReader(new FileReader(rutaEntrada));
            String linea;

            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split(":");

                if (partes.length == 2) {
                    String clave = partes[0].trim();      // <-- limpia espacios
                    String valor = partes[1].trim();      // <-- limpia espacios

                    tabla.put(clave, Integer.parseInt(valor));
                }
            }
            br.close();

            List<Map.Entry<String, Integer>> lista = new ArrayList<>(tabla.entrySet());
            lista.sort(Map.Entry.comparingByValue());

            BufferedWriter bw = new BufferedWriter(new FileWriter(rutaSalida));

            for (Map.Entry<String, Integer> entrada : lista) {
                bw.write(entrada.getKey() + ":" + entrada.getValue());
                bw.newLine();
            }

            bw.close();

            System.out.println("Archivo ordenado creado correctamente en:");
            System.out.println(rutaSalida);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}
