package br.com.fiap.tds.tdsq.library.service;

import java.util.List;
import java.util.UUID;

public interface ProfileService<T, ID> {

    List<T> findAll();

    T findById(ID id);

    T create(T profile);

    void removeById(ID id);

    boolean existsById(ID id);

    void removeByInstance(T profile);

    T partialUpdate(UUID id, T profile);

}
