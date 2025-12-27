package com.examly.springapp.service;


import java.util.List;


import com.examly.springapp.model.Grievance;

public interface  GrievanceService {
    Grievance saveGrievance(Grievance grievance);

    List<Grievance> getAllGrievances();

     Grievance getGrievanceById(Long grievanceId);
     
     Grievance updateGrievance(Long grievanceId,Grievance grievance);
   
     void deleteGrievance(Long grievanceId);

}

