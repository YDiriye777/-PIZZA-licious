import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReceiptWriter {
    public static Path save(Order order) throws IOException {
        Path folder = Paths.get("receipts");
        Files.createDirectories(folder);
        LocalDateTime time = LocalDateTime.now();
        DateTimeFormatter format = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
        Path file = folder.resolve(time.format(format) + ".txt");
        // Never overwrite a previous receipt if two orders share a timestamp.
        while (Files.exists(file)) {
            time = time.plusSeconds(1);
            file = folder.resolve(time.format(format) + ".txt");
        }
        Files.writeString(file, order.getDetails(), StandardOpenOption.CREATE_NEW);
        return file;
    }
}
