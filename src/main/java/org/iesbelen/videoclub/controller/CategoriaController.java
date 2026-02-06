package org.iesbelen.videoclub.controller;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.iesbelen.videoclub.domain.Categoria;
import org.iesbelen.videoclub.dto.CategoriaDTO;
import org.iesbelen.videoclub.service.CategoriaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Slf4j
@CrossOrigin(origins = "http://localhost:4200")
@RestController()
@RequestMapping("/api/v1/categorias")
public class CategoriaController {

    private final CategoriaService categoriaService;


    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }


    @GetMapping(params = {"!buscar", "!ordenar"})
    public ResponseEntity<List<Categoria>> all() {
        log.info("ACCEDIENDO A DATOS DE CATEGORIA");
        return ResponseEntity.ok(categoriaService.all());
    }

    @GetMapping
    public ResponseEntity<List<CategoriaDTO>> allByFilter(
            @RequestParam("buscar") Optional<String> search,
            @RequestParam("ordenar") Optional<String> order) {

        log.info("Accediendo a categorías filtradas: buscar={}, ordenar={}", search, order);
        return ResponseEntity.ok(this.categoriaService.queryCustomCategoria(search, order));
    }


    @PostMapping
    public ResponseEntity<Categoria> addCategoria(@Valid @RequestBody Categoria categoria) {
        log.info("CREANDO CATEGORIA: {}", categoria.getNombre());

        return new ResponseEntity<>(this.categoriaService.save(categoria), HttpStatus.CREATED);

    }

    @GetMapping("/{id}")
    public ResponseEntity<Categoria> one(@PathVariable Long id) {
        return ResponseEntity.ok(this.categoriaService.one(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Categoria> replace(@PathVariable Long id, @Valid @RequestBody Categoria categoria) {

        return ResponseEntity.ok(this.categoriaService.replace(id, categoria));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        this.categoriaService.delete(id);
    }
}
