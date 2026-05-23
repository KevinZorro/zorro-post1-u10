package com.universidad.productosservice.repository;

import com.universidad.productosservice.domain.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
    
    // Buscar productos por nombre
    List<Producto> findByNombre(String nombre);
    
    // Buscar productos con nombre que contenga texto
    List<Producto> findByNombreContainingIgnoreCase(String nombre);
    
    // Buscar productos por rango de precio
    List<Producto> findByPrecioBetween(Double precioMin, Double precioMax);
    
    // Buscar productos con stock mayor a cero
    List<Producto> findByStockGreaterThan(Integer stock);
    
    // Buscar productos agotados
    List<Producto> findByStock(Integer stock);
    
    // Buscar productos ordenados por precio
    List<Producto> findAllByOrderByPrecioAsc();
    List<Producto> findAllByOrderByPrecioDesc();
}
