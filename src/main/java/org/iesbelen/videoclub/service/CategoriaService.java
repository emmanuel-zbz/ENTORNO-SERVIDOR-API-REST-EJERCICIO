package org.iesbelen.videoclub.service;

import org.iesbelen.videoclub.domain.Categoria;
import org.iesbelen.videoclub.dto.CategoriaDTO;
import org.iesbelen.videoclub.exception.CategoriaNotFoundException;
import org.iesbelen.videoclub.repository.CategoriaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    public List<Categoria> all() {
        return categoriaRepository.findAll();
    }

    public Categoria save(Categoria categoria) {
        return this.categoriaRepository.save(categoria);
    }

    public Categoria one(Long id) {
        return this.categoriaRepository.findById(id).orElseThrow(() -> new CategoriaNotFoundException(id));
    }

    @Transactional
    public Categoria replace(Long id, Categoria categoria) {
        return this.categoriaRepository.findById(id).map(c -> {
            categoria.setId(id);

            //Importante recordar: El metodo .save() si ve QUE NO TIENE ID añade una nueva existencia a la BD.
            //Si tiene un ID que existe en la BD, se actualiza
            return this.categoriaRepository.save(categoria);
        }).orElseThrow(() -> new CategoriaNotFoundException(id));
    }

    @Transactional
    public void delete(Long id) {
        if (!this.categoriaRepository.existsById(id)) throw new CategoriaNotFoundException(id);

        this.categoriaRepository.deleteById(id);
    }

    public List<CategoriaDTO> queryCustomCategoria(Optional<String> buscar, Optional<String> ordenar) {
        return this.categoriaRepository.queryCustomCategoria(buscar, ordenar);
    }

}
