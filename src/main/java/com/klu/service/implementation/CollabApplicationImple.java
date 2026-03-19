package com.klu.service.implementation;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klu.dto.CollabApplicationRequest;
import com.klu.model.CollabApplication;
import com.klu.model.Collaboration;
import com.klu.model.Student;
import com.klu.repository.CollabApplicationRepo;
import com.klu.repository.CollaborationRepo;
import com.klu.repository.StudentRepo;
import com.klu.service.CollabApplicationService;

@Service
public class CollabApplicationImple implements CollabApplicationService {

	@Autowired
	CollabApplicationRepo collabApplicationRepo;
	@Autowired
	CollaborationRepo collaborationRepo;
	@Autowired
	StudentRepo studentRepo;
	
	/*public String createCollabApplication(CollabApplication app) {
	    Student student = studentRepo.findById(app.getStudent().getStudentId())
	        .orElseThrow(() -> new RuntimeException("Student not found"));
	    Collaboration collaboration = collaborationRepo.findById(
	        app.getCollaboration().getCollaboration_id()
	    ).orElseThrow(() -> new RuntimeException("Collaboration not found"));
	    app.setStudent(student);
	    app.setCollaboration(collaboration);

	    collabApplicationRepo.save(app);

	    return "Application Created Successfully";
	}*/

	@Override
	public List<CollabApplication> getAllCollabApplications() {
		return collabApplicationRepo.findAll();
	}

	@Override
	public List<CollabApplication> getMyApplications(Long studentId) {
		return collabApplicationRepo.findByStudent_StudentId(studentId);
	}
	
	
	
	public String apply(CollabApplicationRequest req) {

	    Student student = studentRepo.findById(req.getStudentId())
	            .orElseThrow(() -> new RuntimeException("Student not found"));

	    Collaboration collaboration = collaborationRepo.findById(req.getCollaborationId())
	            .orElseThrow(() -> new RuntimeException("Collaboration not found"));

	    CollabApplication app = new CollabApplication();
	    app.setStudent(student);
	    app.setCollaboration(collaboration);

	    collabApplicationRepo.save(app);

	    return "Application Created Successfully";
	}

	@Override
	public String createCollabApplication(CollabApplication app) {
		// TODO Auto-generated method stub
		return null;
	}
}
