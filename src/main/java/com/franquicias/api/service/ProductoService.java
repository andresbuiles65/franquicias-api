package com.franquicias.api.service;

import com.franquicias.api.dto.request.NombreRequest;
import com.franquicias.api.dto.request.ProductoRequest;
import com.franquicias.api.dto.request.StockRequest;
import com.franquicias.api.dto.response.ProductoResponse;
import com.franquicias.api.entity.Producto;
import com.franquicias.api.entity.Sucursal;
import com.franquicias.api.repository.ProductoRepository;
import com.franquicias.api.repository.SucursalRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductoService {
    private final ProductoRepository productoRepository;
    private final SucursalRepository sucursalRepository;

    public ProductoService(ProductoRepository productoRepository,
                           SucursalRepository sucursalRepository) {
        this.productoRepository = productoRepository;
        this.sucursalRepository = sucursalRepository;
    }

    @Transactional
    public ProductoResponse crear(Long sucursalId, ProductoRequest request) {


        Sucursal sucursal = sucursalRepository.findById(sucursalId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Sucursal no encontrada con id: " + sucursalId
                ));

        Producto nuevo = new Producto(request.nombre(), request.stock(), sucursal);
        Producto guardado = productoRepository.save(nuevo);

        return aResponse(guardado);
    }
    public List<ProductoResponse> listarPorSucursal(Long sucursalId) {

        if (!sucursalRepository.existsById(sucursalId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Sucursal no encontrada con id: " + sucursalId
            );
        }

        List<Producto> productos = productoRepository.findBySucursalId(sucursalId);
        List<ProductoResponse> respuesta = new ArrayList<>();
        for (Producto p : productos) {
            respuesta.add(aResponse(p));
        }
        return respuesta;
    }
    public ProductoResponse buscarPorId(Long id) {
        Producto producto = buscarEntidad(id);
        return aResponse(producto);
    }

    @Transactional
    public ProductoResponse actualizarStock(Long id, StockRequest request) {
        Producto producto = buscarEntidad(id);
        producto.setStock(request.stock());
        return aResponse(producto);
    }
    @Transactional
    public ProductoResponse actualizarNombre(Long id, NombreRequest request) {
        Producto producto = buscarEntidad(id);
        producto.setNombre(request.nombre());
        return aResponse(producto);
    }
    @Transactional
    public void eliminar(Long id) {
        Producto producto = buscarEntidad(id);
        productoRepository.delete(producto);
    }
    private Producto buscarEntidad(Long id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Producto no encontrado con id: " + id
                ));
    }

    private ProductoResponse aResponse(Producto producto) {
        return new ProductoResponse(
                producto.getId(),
                producto.getNombre(),
                producto.getStock(),
                producto.getSucursal().getId()
        );
    }
}
