package br.com.fiap.tds.tdsq.library.domainmodel.repositories;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import br.com.fiap.tds.tdsq.library.domainmodel.Post;
import br.com.fiap.tds.tdsq.library.domainmodel.User;

public interface UserRepository extends JpaRepository<User, UUID> {

    @Query("SELECT u FROM User u WHERE u.name = :name") // JPQL - Java Persistent Query Language
    List<User> findByName(String name);

    List<User> findByEmail(String email);

    List<User> findByNameAndEmail(String name, String email);

    List<User> findByPosts(List<Post> post);

}
