package com.cibertec.DAWI_T2_mendivil_daniel.services.implementation;

import com.cibertec.DAWI_T2_mendivil_daniel.entities.DocenteEntity;
import com.cibertec.DAWI_T2_mendivil_daniel.models.Docente;
import com.cibertec.DAWI_T2_mendivil_daniel.repositories.IDocenteRepository;
import com.cibertec.DAWI_T2_mendivil_daniel.services.IDocenteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DocenteService implements IDocenteService {

    private final IDocenteRepository iDocenteRepository;
    private final ObjectMapper objectMapper;

    @Override
    public Docente create(Docente docente) {
        docente.setId(null); // Asegura autogeneración de ID
        DocenteEntity entity = objectMapper.convertValue(docente, DocenteEntity.class);
        DocenteEntity savedEntity = iDocenteRepository.save(entity);
        return objectMapper.convertValue(savedEntity, Docente.class);
    }

    @Override
    public Docente update(Long id, Docente docente) {
        Optional<DocenteEntity> optionalEntity = iDocenteRepository.findById(id);
        if (optionalEntity.isPresent()) {
            DocenteEntity entity = optionalEntity.get();
            entity.setNombres(docente.getNombres());
            entity.setApellidos(docente.getApellidos());
            entity.setCorreo(docente.getCorreo());
            entity.setTelefono(docente.getTelefono());
            entity.setEspecialidad(docente.getEspecialidad());
            entity.setFechaIngreso(docente.getFechaIngreso());
            return objectMapper.convertValue(iDocenteRepository.save(entity), Docente.class);
        }
        return null;
    }

    @Override
    public Docente getById(Long id) {
        return iDocenteRepository.findById(id)
                .map(entity -> objectMapper.convertValue(entity, Docente.class))
                .orElse(null);
    }

    @Override
    public List<Docente> getAll() {
        return objectMapper.convertValue(iDocenteRepository.findAll(), new TypeReference<List<Docente>>() {});
    }

    @Override
    public boolean delete(Long id) {
        if (iDocenteRepository.existsById(id)) {
            iDocenteRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
