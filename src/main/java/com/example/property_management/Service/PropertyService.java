package com.example.property_management.Service;

import com.example.property_management.DTO.DTO;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

public interface PropertyService {
     DTO saveproperty(DTO dto);
     List<DTO> getAllProperties();
     DTO updateproperty(DTO dto, Long propertyId);
     DTO updatePropertyDescription(@RequestBody DTO dto, Long propertyId);
     DTO updatePropertyPrice(@RequestBody DTO dto, Long propertyId);
     void deleteproperty(Long propertyId);


}
