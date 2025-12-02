package com.kimcura.iagenerador.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.kimcura.iagenerador.entity.EjercicioEntity;

@Repository
public interface EjercicioRepository extends JpaRepository<EjercicioEntity, UUID> {

    List<EjercicioEntity> findByNivel(String nivel);

}
