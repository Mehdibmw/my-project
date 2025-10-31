package com.info.student.controller;

import com.info.student.model.StudentIdCard;
import com.info.student.service.StudentIdCardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student-id-cards")
@RequiredArgsConstructor
public class StudentIdCardController {

    private final StudentIdCardService studentIdCardService;

    @GetMapping
    public List<StudentIdCard> getAllCards() {
        return studentIdCardService.getAllCards();
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentIdCard> getCardById(@PathVariable Long id) {
        return ResponseEntity.ok(studentIdCardService.getCardById(id));
    }

    @PostMapping
    public ResponseEntity<StudentIdCard> createCard(@RequestBody StudentIdCard card) {
        return new ResponseEntity<>(studentIdCardService.createCard(card), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentIdCard> updateCard(@PathVariable Long id, @RequestBody StudentIdCard card) {
        return ResponseEntity.ok(studentIdCardService.updateCard(id, card));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCard(@PathVariable Long id) {
        studentIdCardService.deleteCard(id);
        return ResponseEntity.noContent().build();
    }
}
