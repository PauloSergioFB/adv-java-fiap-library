package br.com.fiap.tds.tdsq.library.service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import br.com.fiap.tds.tdsq.library.domainmodel.Post;
import br.com.fiap.tds.tdsq.library.domainmodel.User;
import br.com.fiap.tds.tdsq.library.domainmodel.repositories.UserRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService<User, UUID> {

    private final UserRepository userRepository;

    @Override
    public List<User> findAll() {
        return new ArrayList<>(userRepository.findAll());
    }

    @Override
    public Optional<User> findById(UUID id) {
        return userRepository.findById(id);
    }

    @Override
    public boolean existsById(UUID id) {
        return userRepository.existsById(id);
    }

    @Override
    public User create(User user) {
        return userRepository.save(user);
    }

    @Override
    public User partialUpdate(UUID id, User user) {
        if (!userRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found");
        }

        User userFromDatabase = userRepository.findById(id).orElse(null);

        if (user.getName() != null && !userFromDatabase.getName().equals(user.getName()))
            userFromDatabase.setName(user.getName());

        if (user.getEmail() != null && !userFromDatabase.getEmail().equals(user.getEmail()))
            userFromDatabase.setEmail(user.getEmail());

        if (user.getPassword() != null && !userFromDatabase.getPassword().equals(user.getPassword()))
            userFromDatabase.setPassword(user.getPassword());

        return create(userFromDatabase);
    }

    @Override
    public void removeById(UUID id) {
        userRepository.deleteById(id);
    }

    @Override
    public void removeByInstance(User user) {
        removeById(user.getId());
    }

    @Override
    public List<? extends User> findByEmail(String email) {
        List<User> users = new LinkedList<>();
        users.addAll(userRepository.findByEmail(email));
        return users;
    }

    @Override
    public List<? extends User> findByName(String name) {
        List<User> users = new LinkedList<>();
        users.addAll(userRepository.findByName(name));
        return users;
    }

    @Override
    public Page<User> findAllPaged(Pageable pageable) {
        return userRepository.findAll(pageable);
    }

    public Collection<Post> getAllPostsFromUser(User user) {
        return user.getPosts();
    }

}
