package Interfaces;


import java.util.Optional;

public interface Repository<T> {
    Optional<T> findById(Long id);

    boolean exists(String entity);
    void save(T entity);

}


