package br.com.fiap.tds.tdsq.library.service;

import java.util.List;
import java.util.UUID;

public interface PostService<T, ID> {

    List<T> findAll();

    T findById(ID id);

    T create(T post);

    void removeById(ID id);

    boolean existsById(ID id);

    void removeByInstance(T post);

    T partialUpdate(UUID id, T post);

}
