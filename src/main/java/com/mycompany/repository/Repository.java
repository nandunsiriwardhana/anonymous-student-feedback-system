package com.mycompany.repository;

import java.util.Optional;

public interface Repository<T, ID>{

    void save(T object);
    Optional<T> findById(ID id);
}