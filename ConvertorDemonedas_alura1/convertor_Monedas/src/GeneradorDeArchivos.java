import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class GeneradorDeArchivos {
    public void guardarjson(RegistroConversion registro) throws IOException {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        // El nombre del archivo ahora incluye la moneda para no sobrescribirse siempre igual
        FileWriter escritura = new FileWriter("conversion_" + registro.monedaDestino() + ".json");
        escritura.write(gson.toJson(registro));
        escritura.close();
        }
    }

