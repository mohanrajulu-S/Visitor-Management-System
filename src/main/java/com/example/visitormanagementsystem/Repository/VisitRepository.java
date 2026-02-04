package com.example.visitormanagementsystem.Repository;

import com.example.visitormanagementsystem.Entity.Visit;
import com.example.visitormanagementsystem.Entity.VisitStatus;
import com.example.visitormanagementsystem.Entity.Visitor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface VisitRepository extends JpaRepository<Visit, Long>
{
    boolean existsByVisitorAndVisitStatus(Visitor visitor, VisitStatus visitStatus);
}
