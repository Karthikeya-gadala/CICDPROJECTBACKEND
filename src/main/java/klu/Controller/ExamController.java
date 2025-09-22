package klu.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import klu.Model.ExamManager;

@RestController
@RequestMapping("CICDPROJECT")
@CrossOrigin("*")
public class ExamController {
	@Autowired
	ExamManager EM;
	@GetMapping("exams")
	public String test()
	{
		return EM.getExams();
	}
}
