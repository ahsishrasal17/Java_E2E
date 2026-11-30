package org.ashish.learning.Exception_and_Generics.Mini_Project;

import java.util.*;
import java.util.function.Function;

public class InMemoryRepository<T> implements Repository<T> {

    private final Map<String, T> store = new LinkedHashMap<>();

    private final Function<T, String> idExtractor;

    public InMemoryRepository(Function<T, String> idExtractor){
        this.idExtractor = idExtractor;
    }

    @Override
    public void save(T item){
        store.put(idExtractor.apply(item), item);
    }

    @Override
    public Optional<T> findById(String id){
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<T> findAll(){
        return new ArrayList<>(store.values());
    }
}
