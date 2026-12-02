package ru.netology.kdmitrenko;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

public class MovieInterestRepository {

    private final Map<String, MovieInterest> records = new LinkedHashMap<>();

    public void create(MovieInterest record) {
        String key = String.valueOf(record.getPersonId());
        if (records.containsKey(key)) {
            throw new IllegalArgumentException("Запись с id=" + key + " уже существует");
        }
        records.put(key, record);
    }

    public MovieInterest findById(String personId) {
        return records.get(personId);
    }

    public MovieInterest update(String personId, MovieInterest updated) {
        return records.put(personId, updated);
    }

    public MovieInterest delete(String personId) {
        return records.remove(personId);
    }

    public Collection<MovieInterest> findAll() {
        return records.values();
    }
}
