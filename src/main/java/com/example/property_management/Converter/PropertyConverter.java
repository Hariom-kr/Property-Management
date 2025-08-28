package com.example.property_management.Converter;

import com.example.property_management.DTO.DTO;
import com.example.property_management.PropertyEntity.PropertyEntity;
import org.springframework.stereotype.Component;

@Component
public class PropertyConverter {

    // DTO → Entity
    public PropertyEntity convertDtoToEntity(DTO dto) {
        PropertyEntity pe = new PropertyEntity();
        pe.setTitle(dto.getTitle());
        pe.setAddress(dto.getAddress());
        pe.setEmail(dto.getEmail());
        pe.setOwnername(dto.getOwnername());
        pe.setPrice(dto.getPrice());
        pe.setDescription(dto.getDescription());
        return pe;
    }

    // Entity → DTO
    public DTO convertEntityToDto(PropertyEntity entity) {
        DTO dto = new DTO();
        dto.setTitle(entity.getTitle());
        dto.setId(entity.getId());
        dto.setAddress(entity.getAddress());
        dto.setEmail(entity.getEmail());
        dto.setOwnername(entity.getOwnername());
        dto.setPrice(entity.getPrice());
        dto.setDescription(entity.getDescription());
        return dto;
    }
}
