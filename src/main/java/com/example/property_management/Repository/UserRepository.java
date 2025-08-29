package com.example.property_management.Repository;
import com.example.property_management.PropertyEntity.UserEntity;
import org.springframework.data.repository.CrudRepository;

public interface UserRepository extends CrudRepository<UserEntity, Long> {
}
