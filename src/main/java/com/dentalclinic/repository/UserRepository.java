
package com.dentalclinic.repository;

import com.dentalclinic.model.User;

import java.util.List;
import java.util.Optional;

public interface UserRepository {

    List<User> findAll();

    Optional<User> findById(int userId);

    Optional<User> findByUsername(String username);

    boolean save(User user);

    boolean update(User user);

    boolean updatePassword(int userId, String hashedPassword);

    boolean delete(int userId);
}
