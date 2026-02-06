package org.iesbelen.videoclub.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import org.iesbelen.videoclub.dto.CategoriaDTO;

import java.util.List;
import java.util.Optional;

public class CategoriaCustomRepositoryImpl implements CategoriaCustomRepository {

    private EntityManager em;

    public CategoriaCustomRepositoryImpl(EntityManager em) {
        this.em = em;
    }

    @Override
    public List<CategoriaDTO> queryCustomCategoria(Optional<String> buscar, Optional<String> ordenar) {
        StringBuilder queryBuilder = new StringBuilder("SELECT new org.iesbelen.videoclub.dto.CategoriaDTO(C.id, C.nombre, SIZE(C.peliculas)) FROM Categoria C");
        if (buscar.isPresent()) {
            queryBuilder.append(" WHERE C.nombre LIKE :nombre");
        }
        if (ordenar.isPresent()) {
            if ("asc".equalsIgnoreCase(ordenar.get())) {
                queryBuilder.append(" ORDER BY C.nombre ASC");
            } else if ("desc".equalsIgnoreCase(ordenar.get())) {
                queryBuilder.append(" ORDER BY C.nombre DESC");
            }
        }

        TypedQuery<CategoriaDTO> query = em.createQuery(queryBuilder.toString(), CategoriaDTO.class);
        
        if (buscar.isPresent()) {
            query.setParameter("nombre", "%" + buscar.get() + "%");
        }
        return query.getResultList();
    }
}
