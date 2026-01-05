package ir.maktabsharif138.repositories;

import ir.maktabsharif138.entities.User;
import ir.maktabsharif138.repositories.base.AbstractCrudRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;

public class UserRepositoryImpl extends AbstractCrudRepository<User, Integer> implements UserRepository {
    public UserRepositoryImpl(EntityManager em) {
        super(em, User.class);
    }

    @Override
    public User findByUsername(String username) {
        try {
            return em.createQuery("FROM User u WHERE u.username = :username", User.class)
                    .setParameter("username",username).getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }
}
