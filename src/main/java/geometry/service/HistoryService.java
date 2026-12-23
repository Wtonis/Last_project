package geometry.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import geometry.model.Result;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class HistoryService {
    private static final String HISTORY_FILE = "history.json";
    private final File file = new File(HISTORY_FILE);
    private final ObjectMapper mapper = new ObjectMapper();

    public List<Result> load() throws IOException {
        if (!file.exists()) {
            return new ArrayList<>();
        }
        Result[] results = mapper.readValue(file, Result[].class);
        if (results == null) {
            throw new IOException("Некорректный файл истории");
        }
        for (Result result : results) {
            if (result == null || result.type() == null || result.description() == null
                    || !Double.isFinite(result.value()) || result.value() <= 0) {
                throw new IOException("Некорректный результат в истории");
            }
        }
        return new ArrayList<>(Arrays.asList(results));
    }

    public void save(List<Result> results) throws IOException {
        mapper.writerWithDefaultPrettyPrinter().writeValue(file, results);
    }
}
