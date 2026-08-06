package com.cibertec.DAWI_T2_mendivil_daniel.controllers;

import com.cibertec.DAWI_T2_mendivil_daniel.models.Docente;
import com.cibertec.DAWI_T2_mendivil_daniel.services.IDocenteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/docentes")
@RequiredArgsConstructor
public class DocenteController {

    private final IDocenteService iDocenteService;

    // GET /docentes
    @GetMapping
    public ResponseEntity<List<Docente>> getAll() {
        return ResponseEntity.ok(iDocenteService.getAll());
    }

    // GET /docentes/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Docente> getById(@PathVariable Long id) {
        Docente docente = iDocenteService.getById(id);
        if (docente == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(docente);
    }

    // POST /docentes
    @PostMapping
    public ResponseEntity<Docente> create(@RequestBody @Valid Docente docente) {
        Docente creado = iDocenteService.create(docente);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    // PUT /docentes/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Docente> update(@PathVariable Long id, @RequestBody @Valid Docente docente) {
        Docente actualizado = iDocenteService.update(id, docente);
        if (actualizado == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(actualizado);
    }

    // DELETE /docentes/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        boolean eliminado = iDocenteService.delete(id);
        if (!eliminado) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.noContent().build();
    }
}
