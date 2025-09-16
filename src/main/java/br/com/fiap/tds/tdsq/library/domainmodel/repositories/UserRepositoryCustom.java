package br.com.fiap.tds.tdsq.library.domainmodel.repositories;

public interface UserRepositoryCustom<User, UUID> {

    public User fetchByEmail(String Email);

}
