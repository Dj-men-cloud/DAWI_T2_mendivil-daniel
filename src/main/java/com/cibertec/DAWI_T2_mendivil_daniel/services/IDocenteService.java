package com.cibertec.DAWI_T2_mendivil_daniel.services;

import com.cibertec.DAWI_T2_mendivil_daniel.models.Docente;

import java.util.List;

public interface IDocenteService {
    Docente create(Docente docente);
    Docente update(Long id, Docente docente);
    Docente getById(Long id);
    List<Docente> getAll();
    boolean delete(Long id);
}
