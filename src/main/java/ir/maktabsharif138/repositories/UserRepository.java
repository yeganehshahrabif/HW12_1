package ir.maktabsharif138.repositories;

import ir.maktabsharif138.entities.User;
import ir.maktabsharif138.repositories.base.CrudRepository;

public interface UserRepository extends CrudRepository<User, Integer> {
    User findByUsername(String username);
}
