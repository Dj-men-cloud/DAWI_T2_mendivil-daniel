package com.cibertec.DAWI_T2_mendivil_daniel.repositories;

import com.cibertec.DAWI_T2_mendivil_daniel.entities.DocenteEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IDocenteRepository extends JpaRepository<DocenteEntity, Long> {
}
