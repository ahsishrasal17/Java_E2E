package org.ashish.learning.Exception_and_Generics.Mini_Project;

import java.util.List;
import java.util.Optional;

public interface Repository<T> {

    void save(T item);

    Optional<T> findById(String id);

    List<T> findAll();
}
