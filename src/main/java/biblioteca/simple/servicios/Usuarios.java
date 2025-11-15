package biblioteca.simple.servicios;

import biblioteca.simple.modelo.Usuario;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.FileReader;
import java.io.FileWriter;
import java.lang.reflect.Type;
import java.util.List;

public class Usuarios {

    private static final String ARCHIVO = "usuarios.json";

    public static void exportar(List<Usuario> usuarios) throws Exception {
        Gson gson = new Gson();
        FileWriter fw = new FileWriter(ARCHIVO);
        gson.toJson(usuarios, fw);
        fw.close();
    }

    public static List<Usuario> importar() throws Exception {
        Gson gson = new Gson();
        FileReader fr = new FileReader(ARCHIVO);
        Type tipoLista = new TypeToken<List<Usuario>>(){}.getType();
        List<Usuario> lista = gson.fromJson(fr, tipoLista);
        fr.close();
        return lista;
    }
}
