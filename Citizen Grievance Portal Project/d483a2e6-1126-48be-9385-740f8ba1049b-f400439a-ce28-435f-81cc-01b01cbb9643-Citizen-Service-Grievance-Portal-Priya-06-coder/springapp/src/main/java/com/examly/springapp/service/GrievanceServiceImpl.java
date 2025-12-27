package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Grievance;
import com.examly.springapp.repository.GrievanceRepository;

@Service
public class GrievanceServiceImpl implements GrievanceService{
    @Autowired
    GrievanceRepository grievanceRepository;

    @Override
    public Grievance saveGrievance(Grievance grievance) {
        return grievanceRepository.save(grievance);
    }

    @Override
    public List<Grievance> getAllGrievances() {
        return grievanceRepository.findAll();
    }

    @Override
    public Grievance getGrievanceById(Long grievanceId) {
        return grievanceRepository.findById(grievanceId).orElse(null);
    }

    @Override
    public Grievance updateGrievance(Long grievanceId, Grievance grievance) {
        grievance.setGrievanceId(grievanceId);
        return grievanceRepository.save(grievance);
    }

    @Override
    public void deleteGrievance(Long grievanceId) {
        grievanceRepository.deleteById(grievanceId);
    }
}
