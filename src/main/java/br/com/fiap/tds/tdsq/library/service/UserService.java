package br.com.fiap.tds.tdsq.library.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UserService<T, ID> {

    public List<T> findAll();

    public Optional<T> findById(ID id);

    public List<? extends T> findByEmail(String email);

    public List<? extends T> findByName(String name);

    public T create(T user);

    public void removeById(ID id);

    public boolean existsById(ID id);

    public void removeByInstance(T user);

    public T partialUpdate(UUID id, T user);

    public Page<T> findAllPaged(Pageable pageable);

}
