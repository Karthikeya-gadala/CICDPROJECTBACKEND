package klu.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import klu.Model.Exam;

@Repository
public interface ExamRepo extends JpaRepository<Exam, Long> {
	
}
