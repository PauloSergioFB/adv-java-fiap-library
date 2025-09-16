package br.com.fiap.tds.tdsq.library.service;

import java.util.List;
import java.util.UUID;

public interface TagService<T, ID> {

    List<T> findAll();

    T findById(ID id);

    T create(T tag);

    void removeById(ID id);

    boolean existsById(ID id);

    void removeByInstance(T tag);

    T partialUpdate(UUID id, T tag);

}
