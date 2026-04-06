package com.adopt.radius.mvno.Repository;

import com.adopt.radius.mvno.Entity.Mvno;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface MvnoRepository extends JpaRepository<Mvno,Long> {

    @Query("select t.name from Mvno t where t.id=:id")
    String findMvnoNameById(Long id);

    @Query("select distinct t.id from Mvno t")
    List<Long> findAllMvnoId();

}
