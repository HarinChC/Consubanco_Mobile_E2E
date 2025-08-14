package consubanco.utils;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.util.List;
import java.util.Map;

public class LeerJson {
    public static List<Map<String, String>> leerUsuarios() throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        return mapper.readValue(
                new File("src/main/java/consubanco/Models/DatosUsuario.json"),
                List.class
        );
    }
}
