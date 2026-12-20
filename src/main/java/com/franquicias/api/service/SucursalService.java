package com.franquicias.api.service;

import com.franquicias.api.dto.request.NombreRequest;
import com.franquicias.api.dto.request.SucursalRequest;
import com.franquicias.api.dto.response.SucursalResponse;
import com.franquicias.api.entity.Franquicia;
import com.franquicias.api.entity.Sucursal;
import com.franquicias.api.repository.FranquiciaRepository;
import com.franquicias.api.repository.SucursalRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
public class SucursalService {

    private final SucursalRepository sucursalRepository;
    private final FranquiciaRepository franquiciaRepository;

    public SucursalService(SucursalRepository sucursalRepository,
                           FranquiciaRepository franquiciaRepository) {
        this.sucursalRepository = sucursalRepository;
        this.franquiciaRepository = franquiciaRepository;
    }

    @Transactional
    public SucursalResponse crear(Long franquiciaId, SucursalRequest request) {
        Franquicia franquicia = franquiciaRepository.findById(franquiciaId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Franquicia no encontrada con id: " + franquiciaId
                ));

        Sucursal nueva = new Sucursal(request.nombre(), franquicia);
        Sucursal guardada = sucursalRepository.save(nueva);

        return aResponse(guardada);
    }
    public List<SucursalResponse> listarPorFranquicia(Long franquiciaId) {

        if (!franquiciaRepository.existsById(franquiciaId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Franquicia no encontrada con id: " + franquiciaId
            );
        }
        List<Sucursal> sucursales = sucursalRepository.findByFranquiciaId(franquiciaId);
        List<SucursalResponse> respuesta = new ArrayList<>();
        for (Sucursal s : sucursales) {
            respuesta.add(aResponse(s));
        }
        return respuesta;
    }

    public SucursalResponse buscarPorId(Long id) {
        Sucursal sucursal = buscarEntidad(id);
        return aResponse(sucursal);
    }

    @Transactional
    public SucursalResponse actualizarNombre(Long id, NombreRequest request) {
        Sucursal sucursal = buscarEntidad(id);
        sucursal.setNombre(request.nombre());
        return aResponse(sucursal);
    }

    private Sucursal buscarEntidad(Long id) {
        return sucursalRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Sucursal no encontrada con id: " + id
                ));
    }

    private SucursalResponse aResponse(Sucursal sucursal) {
        return new SucursalResponse(
                sucursal.getId(),
                sucursal.getNombre(),
                sucursal.getFranquicia().getId()
        );
    }

}
