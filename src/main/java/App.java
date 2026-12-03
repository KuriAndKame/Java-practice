import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main (String[] args) {
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
        try {
            List<Student> students = objectMapper.readValue(new File("src/main/resources/StudentsAndBooks.json"), new TypeReference<List<Student>>() {});
            students.stream().peek(s -> System.out.printf(s.toString()))
                    .flatMap(s -> s.getListOfBook().stream())
                    .filter(b -> b.getPublishDate().isAfter(LocalDate.of(2000, 12, 31)))
                    .sorted((b1, b2) -> Integer.compare(b1.getNumberOfPages(), b2.getNumberOfPages()))
                    .distinct()
                    .limit(3)
                    .map(b -> b.getPublishDate().getYear())
                    .findFirst()
                    .ifPresentOrElse(b -> System.out.print(b), () -> System.out.println("Такая книга отстутвует"));

        } catch (IOException e) {
            throw new RuntimeException(e);
        }



    }
}
