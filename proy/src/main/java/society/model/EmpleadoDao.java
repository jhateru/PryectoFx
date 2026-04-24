package society.model;

import java.io.*;
import java.util.*;

public class EmpleadoDao {
    private final String FILE_PATH = "data/empleado.csv";

    public EmpleadoDao() {
        File file = new File("data");
        if (!file.exists()) {
            file.mkdirs();
        }
    }

    public List<Empleado> listarTodos() {
        List<Empleado> lista = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_PATH))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(",");
                if (datos.length >= 2) {
                    lista.add(new Empleado(datos[0], datos[1]));
                }
            }
        } catch (FileNotFoundException e) {
            // Archivo no existe aún, devolvemos lista vacía
        } catch (IOException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public void guardar(Empleado emp) {
        List<Empleado> todos = listarTodos();
        boolean actualizado = false;
        for (int i = 0; i < todos.size(); i++) {
            if (todos.get(i).getNombre().equalsIgnoreCase(emp.getNombre())) {
                todos.set(i, emp);
                actualizado = true;
                break;
            }
        }
        if (!actualizado) {
            todos.add(emp);
        }
        escribirArchivo(todos);
    }

    public void eliminar(String nombre) {
        List<Empleado> todos = listarTodos();
        todos.removeIf(e -> e.getNombre().equalsIgnoreCase(nombre));
        escribirArchivo(todos);
    }

    private void escribirArchivo(List<Empleado> empleados) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_PATH))) {
            for (Empleado e : empleados) {
                pw.println(e.getNombre() + "," + e.getNivel());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
