package klu.Model;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.google.gson.GsonBuilder;

import klu.Repository.ExamRepo;
@Service
public class ExamManager {
	
	@Autowired
	ExamRepo ER;
	
	public String getExams()
	{
		List<Exam> exams = ER.findAll();
		return new GsonBuilder().create().toJson(exams);
	}
	
}
