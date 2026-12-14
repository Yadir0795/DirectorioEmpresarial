package empresa;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.UncheckedIOException;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/** Adaptador temporal para conservar compatibilidad con datos serializados existentes. */
public class RepositorioBinarioEmpresas implements RepositorioEmpresas {

    private final Path archivo;
    private List<Empresa> empresas;

    public RepositorioBinarioEmpresas(Path archivo) {
        this.archivo = Objects.requireNonNull(archivo, "archivo").toAbsolutePath();
        this.empresas = cargar();
    }

    @Override
    public List<Empresa> obtenerTodas() {
        return Collections.unmodifiableList(new ArrayList<>(empresas));
    }

    @Override
    public Empresa buscarPorCedula(String cedula) {
        for (Empresa empresa : empresas) {
            if (Objects.equals(empresa.getCedula(), cedula)) {
                return empresa;
            }
        }
        return null;
    }

    @Override
    public boolean agregar(Empresa empresa) {
        Objects.requireNonNull(empresa, "empresa");
        if (buscarPorCedula(empresa.getCedula()) != null) {
            return false;
        }

        List<Empresa> actualizadas = new ArrayList<>(empresas);
        actualizadas.add(empresa);
        guardar(actualizadas);
        empresas = actualizadas;
        return true;
    }

    @Override
    public boolean actualizar(Empresa empresaActualizada) {
        Objects.requireNonNull(empresaActualizada, "empresaActualizada");
        for (int i = 0; i < empresas.size(); i++) {
            if (Objects.equals(empresas.get(i).getCedula(), empresaActualizada.getCedula())) {
                List<Empresa> actualizadas = new ArrayList<>(empresas);
                actualizadas.set(i, empresaActualizada);
                guardar(actualizadas);
                empresas = actualizadas;
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean eliminarPorCedula(String cedula) {
        for (int i = 0; i < empresas.size(); i++) {
            if (Objects.equals(empresas.get(i).getCedula(), cedula)) {
                List<Empresa> actualizadas = new ArrayList<>(empresas);
                actualizadas.remove(i);
                guardar(actualizadas);
                empresas = actualizadas;
                return true;
            }
        }
        return false;
    }

    private List<Empresa> cargar() {
        if (!Files.exists(archivo)) {
            return new ArrayList<>();
        }

        try (FileInputStream archivoEntrada = new FileInputStream(archivo.toFile())) {
            try (ObjectInputStream entrada = new ObjectInputStream(archivoEntrada)) {
                Object contenido = entrada.readObject();
                if (!(contenido instanceof List<?>)) {
                    throw new IllegalStateException("El archivo de empresas no contiene una lista válida.");
                }

                List<Empresa> resultado = new ArrayList<>();
                for (Object elemento : (List<?>) contenido) {
                    if (!(elemento instanceof Empresa)) {
                        throw new IllegalStateException("El archivo contiene un registro que no es una empresa.");
                    }
                    resultado.add((Empresa) elemento);
                }
                return resultado;
            }
        } catch (IOException | ClassNotFoundException e) {
            throw new IllegalStateException("No se pudo cargar el archivo de empresas: " + archivo, e);
        }
    }

    private void guardar(List<Empresa> empresasAGuardar) {
        Path temporal = null;
        try {
            Files.createDirectories(archivo.getParent());
            temporal = Files.createTempFile(archivo.getParent(), "empresas-", ".tmp");

            try (ObjectOutputStream salida = new ObjectOutputStream(new FileOutputStream(temporal.toFile()))) {
                salida.writeObject(empresasAGuardar);
            }

            try {
                Files.move(temporal, archivo,
                        StandardCopyOption.ATOMIC_MOVE,
                        StandardCopyOption.REPLACE_EXISTING);
            } catch (AtomicMoveNotSupportedException e) {
                Files.move(temporal, archivo, StandardCopyOption.REPLACE_EXISTING);
            }
        } catch (IOException e) {
            throw new UncheckedIOException("No se pudieron guardar las empresas en " + archivo, e);
        } finally {
            if (temporal != null) {
                try {
                    Files.deleteIfExists(temporal);
                } catch (IOException ignored) {
                    // El temporal se limpia al completar correctamente el reemplazo.
                }
            }
        }
    }
}
