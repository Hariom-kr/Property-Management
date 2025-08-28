package com.example.property_management.PropertyController;

import com.example.property_management.DTO.DTO;
import com.example.property_management.Service.PropertyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.ResponseExtractor;

import java.util.List;

@RestController
@RequestMapping("/api/properties")
public class Controller {

    @Autowired
    private PropertyService propertyService;

    @PostMapping("/list")
    public ResponseEntity<DTO> saveProperty(@RequestBody DTO dto) {
        dto = propertyService.saveproperty(dto);
        return new ResponseEntity<>(dto, HttpStatus.CREATED);
    }
    @GetMapping("/list")
    public ResponseEntity<List<DTO>> getAllProperties() {
        List<DTO> propertyList = propertyService.getAllProperties();
        return ResponseEntity.ok(propertyList);
    }
    @PutMapping("/list/{propertyId}")
    public ResponseEntity<DTO> updateproperty(@RequestBody DTO dto, @PathVariable Long propertyId)
    {
       dto= propertyService.updateproperty(dto,propertyId);
        ResponseEntity<DTO> responseEntity=new ResponseEntity<>(dto, HttpStatus.OK);
         return responseEntity;
    }
    @PatchMapping("/update-description/{propertyId}")
            public ResponseEntity updatePropertyDescription(@RequestBody DTO dto, @PathVariable Long propertyId)
    {
        dto= propertyService.updatePropertyDescription(dto,propertyId);
        ResponseEntity<DTO> responseEntity=new ResponseEntity<>(dto, HttpStatus.OK);
        return responseEntity;

    }
    @PatchMapping("/update-price/{propertyId}")
    public ResponseEntity updatePropertyPrice(@RequestBody DTO dto,@PathVariable Long propertyId)
    {
        dto= propertyService.updatePropertyPrice(dto,propertyId);
        ResponseEntity<DTO> responseEntity=new ResponseEntity<>(dto, HttpStatus.OK);
        return responseEntity;

    }
    @DeleteMapping("/delete-property/{propertyId}")
    public ResponseEntity deleteproperty(@PathVariable Long propertyId)
    {
        propertyService.deleteproperty(propertyId);
        ResponseEntity<Void> responseEntity=new ResponseEntity<>(null, HttpStatus.OK);
        return responseEntity;

    }
}
