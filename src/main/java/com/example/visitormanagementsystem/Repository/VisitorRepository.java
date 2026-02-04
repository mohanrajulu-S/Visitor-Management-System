package com.example.visitormanagementsystem.Repository;

import com.example.visitormanagementsystem.Entity.Visitor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface VisitorRepository extends JpaRepository<Visitor,Long>
{
    boolean existsByEmail(String email);

    boolean existsByPhoneNumber(String phoneNumber);

    boolean existsByIdProofNumber(String idProofNumber);
}
