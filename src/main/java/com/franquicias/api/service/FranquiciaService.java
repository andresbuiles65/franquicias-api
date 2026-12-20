package com.franquicias.api.service;

import com.franquicias.api.dto.request.FranquiciaRequest;
import com.franquicias.api.dto.request.NombreRequest;
import com.franquicias.api.dto.response.FranquiciaResponse;
import com.franquicias.api.dto.response.ProductoMayorStockResponse;
import com.franquicias.api.entity.Franquicia;
import com.franquicias.api.entity.Producto;
import com.franquicias.api.entity.Sucursal;
import com.franquicias.api.repository.FranquiciaRepository;
import com.franquicias.api.repository.ProductoRepository;
import com.franquicias.api.repository.SucursalRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class FranquiciaService {

    private final FranquiciaRepository franquiciaRepository;
    private final SucursalRepository sucursalRepository;
    private final ProductoRepository productoRepository;

    public FranquiciaService(FranquiciaRepository franquiciaRepository,
                             SucursalRepository sucursalRepository,
                             ProductoRepository productoRepository) {
        this.franquiciaRepository = franquiciaRepository;
        this.sucursalRepository = sucursalRepository;
        this.productoRepository = productoRepository;
    }

    @Transactional
    public FranquiciaResponse crear(FranquiciaRequest request) {
        Franquicia nueva = new Franquicia(request.nombre());
        Franquicia guardada = franquiciaRepository.save(nueva);
        return aResponse(guardada);
    }

    public List<FranquiciaResponse> listar() {
        List<Franquicia> franquicias = franquiciaRepository.findAll();
        List<FranquiciaResponse> respuesta = new ArrayList<>();
        for (Franquicia f : franquicias) {
            respuesta.add(aResponse(f));
        }
        return respuesta;
    }

    public FranquiciaResponse buscarPorId(Long id) {
        Franquicia franquicia = buscarEntidad(id);
        return aResponse(franquicia);
    }

    @Transactional
    public FranquiciaResponse actualizarNombre(Long id, NombreRequest request) {
        Franquicia franquicia = buscarEntidad(id);
        franquicia.setNombre(request.nombre());
        return aResponse(franquicia);
    }

    public List<ProductoMayorStockResponse> productosConMayorStock(Long franquiciaId) {


        buscarEntidad(franquiciaId);


        List<Sucursal> sucursales = sucursalRepository.findByFranquiciaId(franquiciaId);

        List<ProductoMayorStockResponse> respuesta = new ArrayList<>();


        for (Sucursal sucursal : sucursales) {
            Optional<Producto> productoTop = productoRepository
                    .findTopBySucursalIdOrderByStockDescIdAsc(sucursal.getId());


            if (productoTop.isPresent()) {
                Producto p = productoTop.get();
                respuesta.add(new ProductoMayorStockResponse(
                        sucursal.getId(),
                        sucursal.getNombre(),
                        p.getId(),
                        p.getNombre(),
                        p.getStock()
                ));
            }
        }

        return respuesta;
    }

    private Franquicia buscarEntidad(Long id) {
        return franquiciaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Franquicia no encontrada con id: " + id
                ));
    }


    private FranquiciaResponse aResponse(Franquicia franquicia) {
        return new FranquiciaResponse(franquicia.getId(), franquicia.getNombre());
    }

}
