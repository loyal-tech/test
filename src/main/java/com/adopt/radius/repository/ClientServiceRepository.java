package com.adopt.radius.repository;

import com.adopt.radius.entity.ClientServiceEntity;
import com.adopt.radius.services.ClientService;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
//@JaversSpringDataAuditable
public interface ClientServiceRepository extends JpaRepository<ClientServiceEntity, Integer> {

   // ClientService findByName(String name);
//    ClientService findByNameAndMvnoId(String name, Integer mvnoId);

//    ClientService getByNameAndMvnoIdIn(String name, List mvnoIds);


//    ClientService getByNameAndMvnoIdEquals(String name, Integer mvnoId);
    ClientServiceEntity getByNameAndMvnoId(String name, Integer mvnoIds);

}
