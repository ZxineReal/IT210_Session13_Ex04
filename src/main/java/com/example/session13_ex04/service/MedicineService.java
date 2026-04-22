package com.example.session13_ex04.service;

import com.example.session13_ex04.model.Medicine;
import com.example.session13_ex04.repository.MedicineRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class MedicineService {
    @Autowired
    private MedicineRepository medicineRepository;

    public void reportExpiredMedicines() {
        List<Medicine> expiredList = medicineRepository.findExpiredMedicines();

        expiredList.forEach(medicine ->
                System.out.println("Thuốc hết hạn: " + medicine.getName() +
                        " - Hạn: " + medicine.getExpiryDate())
        );
    }
}
