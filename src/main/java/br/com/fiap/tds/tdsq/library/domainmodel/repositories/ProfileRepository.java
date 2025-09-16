package br.com.fiap.tds.tdsq.library.domainmodel.repositories;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.fiap.tds.tdsq.library.domainmodel.Profile;

public interface ProfileRepository extends JpaRepository<Profile, UUID> {
}
