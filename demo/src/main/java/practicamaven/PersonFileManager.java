package practicamaven;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import java.io.FileReader;
import java.io.FileWriter;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
public class PersonFileManager {
// Según tu estructura: src/data/person.json
    private static final String PATH = "src/data/person.json";

    // Gson con formato bonito para el archivo
    private final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    // Tipo exacto para List<Person>
    private final Type listType = new TypeToken<ArrayList<Person>>() {}.getType();

    // -------------------- READ ALL --------------------
    public List<Person> readAll() {
        try (FileReader reader = new FileReader(PATH)) {
            List<Person> people = gson.fromJson(reader, listType);
            return (people == null) ? new ArrayList<>() : people;
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    // -------------------- WRITE ALL --------------------
    public void writeAll(List<Person> people) {
        try (FileWriter writer = new FileWriter(PATH)) {
            gson.toJson(people, listType, writer);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
