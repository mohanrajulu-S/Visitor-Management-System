package com.example.visitormanagementsystem.Controller;

import com.example.visitormanagementsystem.Entity.Visitor;
import com.example.visitormanagementsystem.Service.VisitorService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/v1/visitors")
public class VisitorController
{

    private final VisitorService  visitorService;

    public  VisitorController(VisitorService visitorService)
    {
        this.visitorService = visitorService;
    }

    //Registor a new visitor

    @PostMapping("/register")
    public ResponseEntity<Visitor> registerVisitor(@Valid @RequestBody Visitor visitor)
    {
        Visitor savedVisitor=visitorService.registerVisitor(visitor);
        return new ResponseEntity<>(savedVisitor, HttpStatus.CREATED);

    }



}
