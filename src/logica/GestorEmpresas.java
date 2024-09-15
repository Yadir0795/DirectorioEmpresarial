package logica;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Yadir
 */
public class GestorEmpresas {

    // Lista estática compartida para toda la aplicación
    private static List<Empresa> listaEmpresas = new ArrayList<>();
    private static String rutaArchivo;

    // Inicializacion del archivo
    public static void inicializarGestor(String nombreArchivo) {
        String directorioRaiz = System.getProperty("user.dir"); //encuentra la direccion donde esta la aplicacion para manejar una ruta capaz de cambiar
        rutaArchivo = directorioRaiz + File.separator + nombreArchivo;
        listaEmpresas = cargarEmpresas();
    }

    // Cargar las empresas desde el archivo bin
    private static List<Empresa> cargarEmpresas() {
        File archivo = new File(rutaArchivo);
        if (!archivo.exists()) {
            return new ArrayList<>();  // Si no existe, devuelve una lista vacía
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(archivo))) {
            return (List<Empresa>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    // Guardar todas las empresas en el archivo binario
    private static void guardarEmpresas() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(rutaArchivo))) {
            oos.writeObject(listaEmpresas);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Agregar una nueva empresa
    public static boolean agregarEmpresa(Empresa empresa) {
        if (buscarEmpresaPorCedula(empresa.getCedula()) != null) {
            return false;  // Ya existe una empresa con esa cédula
        }
        listaEmpresas.add(empresa);
        guardarEmpresas();
        return true;
    }

    // Buscar una empresa por cédula
    public static boolean verificarEmpresaPorCedula(String cedula) {
        for (Empresa empresa : listaEmpresas) {
            if (empresa.getCedula().equals(cedula)) {
                return true;
            }
        }
        return false;
    }

    // Buscar una empresa por cédula
    public static Empresa buscarEmpresaPorCedula(String cedula) {
        for (Empresa empresa : listaEmpresas) {
            if (empresa.getCedula().equals(cedula)) {
                return empresa;
            }
        }
        return null;
    }

    // Modificar una empresa existente
    public static boolean modificarEmpresa(Empresa empresaModificada) {
        for (int i = 0; i < listaEmpresas.size(); i++) {
            if (listaEmpresas.get(i).getCedula().equals(empresaModificada.getCedula())) {
                listaEmpresas.set(i, empresaModificada);
                guardarEmpresas();
                return true;
            }
        }
        return false;
    }

    // Eliminar una empresa por cédula
    public static boolean eliminarEmpresa(String cedula) {
        Empresa empresa = buscarEmpresaPorCedula(cedula);
        if (empresa != null) {
            listaEmpresas.remove(empresa);
            guardarEmpresas();
            return true;
        }
        return false;
    }

    // Obtener todas las empresas
    public static List<Empresa> obtenerEmpresas() {
        return listaEmpresas;
    }
}
