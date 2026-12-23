package geometry.service;

import geometry.model.Result;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class HistoryManager {
    private final HistoryService storage = new HistoryService();
    private List<Result> results = new ArrayList<>();

    public void load() throws IOException {
        results = storage.load();
    }

    public int size() {
        return results.size();
    }

    public void add(Result result) throws IOException {
        List<Result> updated = new ArrayList<>(results);
        updated.add(result);
        storage.save(updated);
        results = updated;
    }

    public List<Result> getSortedResults() {
        List<Result> sorted = new ArrayList<>(results);
        Collections.sort(sorted);
        return sorted;
    }
}
