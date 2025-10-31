package com.info.student.service;

import com.info.student.model.StudentIdCard;
import com.info.student.repository.StudentIdCardRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentIdCardService {

    private final StudentIdCardRepository studentIdCardRepository;

    public List<StudentIdCard> getAllCards() {
        return studentIdCardRepository.findAll();
    }

    public StudentIdCard getCardById(Long id) {
        return studentIdCardRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student ID Card not found"));
    }

    public StudentIdCard createCard(StudentIdCard card) {
        return studentIdCardRepository.save(card);
    }

    public StudentIdCard updateCard(Long id, StudentIdCard updatedCard) {
        StudentIdCard existingCard = getCardById(id);
        existingCard.setCardNumber(updatedCard.getCardNumber());
        existingCard.setStudent(updatedCard.getStudent());
        return studentIdCardRepository.save(existingCard);
    }

    public void deleteCard(Long id) {
        studentIdCardRepository.deleteById(id);
    }
}
