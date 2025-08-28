package com.example.property_management.Service.Implementation;

import com.example.property_management.Converter.PropertyConverter;
import com.example.property_management.DTO.DTO;
import com.example.property_management.PropertyEntity.PropertyEntity;
import com.example.property_management.Repository.PropertyRepository;
import com.example.property_management.Service.PropertyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.antlr.v4.runtime.tree.xpath.XPath.findAll;

@Service
public class PropertyServiceImpl implements PropertyService {

    @Autowired
    private PropertyRepository repository;

    @Autowired
    private PropertyConverter propertyConverter;

    @Override
    public DTO saveproperty(DTO dto) {
        // Convert DTO → Entity
        PropertyEntity pe = propertyConverter.convertDtoToEntity(dto);
        pe=repository.save(pe);
        // Convert saved Entity → DTO
        DTO Dto = propertyConverter.convertEntityToDto(pe);
        return dto;

    }

    @Override
    public List<DTO> getAllProperties() {
        List<PropertyEntity> listofProps=(List<PropertyEntity>)repository.findAll();
        List<DTO> proplist=new ArrayList<>();
        for(PropertyEntity pe:listofProps)
        {
            DTO dto=propertyConverter.convertEntityToDto(pe);
            proplist.add(dto);

        }
        return proplist;
    }

    @Override
    public DTO updateproperty(DTO dto, Long propertyId)
    {
    Optional<PropertyEntity>optEn=repository.findById(propertyId);
    DTO dto1 =null;
    if(optEn.isPresent())
    {
        PropertyEntity pe=optEn.get();//data from database
        pe.setTitle(dto.getTitle());
        pe.setAddress(dto.getAddress());
        pe.setEmail(dto.getEmail());
        pe.setOwnername(dto.getOwnername());
        pe.setPrice(dto.getPrice());
        pe.setDescription(dto.getDescription());
        dto1=propertyConverter.convertEntityToDto(pe);
        repository.save(pe);

    }
        return dto1;
    }

    @Override
    public DTO updatePropertyDescription(DTO dto, Long propertyId) {
        Optional<PropertyEntity>optEn=repository.findById(propertyId);
        DTO dto1 =null;
        if(optEn.isPresent())
        {
            PropertyEntity pe=optEn.get();//data from database
            pe.setDescription(dto.getDescription());
            dto1=propertyConverter.convertEntityToDto(pe);
            repository.save(pe);

        }
        return dto1;
    }

    @Override
    public DTO updatePropertyPrice(DTO dto, Long propertyId) {
        Optional<PropertyEntity>optEn=repository.findById(propertyId);
        DTO dto1 =null;
        if(optEn.isPresent())
        {
            PropertyEntity pe=optEn.get();//data from database
            pe.setPrice(dto.getPrice());
            dto1=propertyConverter.convertEntityToDto(pe);
            repository.save(pe);

        }
        return dto1;

    }

    @Override
    public void deleteproperty(@PathVariable Long propertyId) {
        repository.deleteById(propertyId);

    }
}
