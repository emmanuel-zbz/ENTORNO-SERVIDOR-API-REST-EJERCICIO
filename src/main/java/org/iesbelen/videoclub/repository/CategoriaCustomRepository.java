package org.iesbelen.videoclub.repository;

import org.iesbelen.videoclub.dto.CategoriaDTO;

import java.util.List;
import java.util.Optional;

public interface CategoriaCustomRepository {

    List<CategoriaDTO> queryCustomCategoria(Optional<String> buscar, Optional<String> ordenar);
}
