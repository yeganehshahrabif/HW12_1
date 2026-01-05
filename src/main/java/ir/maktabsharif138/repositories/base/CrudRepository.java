package ir.maktabsharif138.repositories.base;

import java.util.List;

public interface CrudRepository<T, ID> {
    T save(T entity);
    T findById(ID id);
    List<T> findAll();
    void deleteById(ID id);
    long count();
    boolean existsById(ID id);
}
