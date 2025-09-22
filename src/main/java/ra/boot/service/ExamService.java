package ra.boot.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.query.Param;
import ra.boot.model.dto.ExamDTO;
import ra.boot.model.entity.Exam;

public interface ExamService {
    Page<Exam> findAllAndSearch(Pageable pageable, @Param("search") String search);

    Exam addExam(ExamDTO examDTO);
}
