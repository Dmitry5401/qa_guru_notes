package guru.qa.data;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;
import guru.qa.domain.User;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;

public class FileUserRepository implements UserRepository {

    private final Path path;

    public FileUserRepository(Path path) {
        this.path = path;
    }

    @Override
    public Optional<User> findByUsername(String username) {
        try (InputStream is = Files.newInputStream(path);
             CSVReader reader = new CSVReader(
                 new InputStreamReader(is)
             )) {
            Optional<String[]> userLine = reader.readAll()
                .stream().filter(line ->
                    line[0].equals(username))
                .findFirst();

            return userLine.map(strings -> new User(
                strings[0],
                strings[1]
            ));

        } catch (IOException | CsvException e) {
            throw new RuntimeException(e);
        }
    }
}
