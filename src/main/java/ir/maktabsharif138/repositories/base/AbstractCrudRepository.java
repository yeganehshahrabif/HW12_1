package ir.maktabsharif138.repositories.base;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.util.List;

public abstract class AbstractCrudRepository<T, ID> implements CrudRepository<T, ID> {

    protected final EntityManager em;
    private final Class<T> entityClass;

    public AbstractCrudRepository(EntityManager em, Class<T> entityClass) {
        this.em = em;
        this.entityClass = entityClass;
    }

    @Override
    public T save(T entity) {
        em.getTransaction().begin();
        em.persist(entity);
        em.getTransaction().commit();
        return entity;
    }

    @Override
    public T findById(ID id) {
        return em.find(entityClass, id);
    }

    @Override
    public List<T> findAll() {
        return em.createQuery(" FROM " + entityClass.getSimpleName(), entityClass).getResultList();
    }

    @Override
    public void deleteById(ID id) {
        em.getTransaction().begin();
        T entity = em.find(entityClass, id);
        if (entity != null) {
            em.remove(entity);
        }
        em.getTransaction().commit();
    }

    @Override
    public long count() {
        return em.createQuery("SELECT COUNT(e) FROM " + entityClass.getSimpleName() + " e", Long.class).
                getSingleResult();
    }

    @Override
    public boolean existsById(ID id) {
        return findById(id) != null;
    }

}
