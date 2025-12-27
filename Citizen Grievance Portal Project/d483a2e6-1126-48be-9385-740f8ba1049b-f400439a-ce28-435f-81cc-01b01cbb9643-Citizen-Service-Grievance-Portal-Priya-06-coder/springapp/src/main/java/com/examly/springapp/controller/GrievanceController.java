package com.examly.springapp.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Grievance;
import com.examly.springapp.service.GrievanceService;

@RestController
@RequestMapping("/api/grievances")
public class GrievanceController {

 @Autowired
 private GrievanceService grievanceService;

 @PostMapping
 @ResponseStatus(HttpStatus.CREATED)
 public Grievance addGrievance(@RequestBody Grievance grievance) {
  return grievanceService.saveGrievance(grievance);
 }

 @GetMapping
 public ResponseEntity<Void> getAllGrievances() {
  grievanceService.getAllGrievances();
  return ResponseEntity.noContent().build(); // 204
 }

 @GetMapping("/{id}")
public ResponseEntity<?> getGrievanceById(@PathVariable Long id) {

  Grievance grievance = grievanceService.getGrievanceById(id);

  if (grievance == null) {
    return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Grievance not found"); 
  }

  return ResponseEntity.ok(grievance);
}

 @PutMapping("/{id}")
 public ResponseEntity<Void> updateGrievance(@PathVariable Long id,
            @RequestBody Grievance grievance) {
  grievanceService.updateGrievance(id, grievance);
  return ResponseEntity.ok().build();  // 200
 }

 @DeleteMapping("/{id}")
 public ResponseEntity<Void> deleteGrievance(@PathVariable Long id) {
  grievanceService.deleteGrievance(id);
  return ResponseEntity.noContent().build(); // 204
 }

}


