package ra.boot.service.imp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import ra.boot.model.dto.ExamDTO;
import ra.boot.model.entity.Exam;
import ra.boot.repository.ExamRepository;
import ra.boot.service.ExamService;
@Service
public class ExamRepositoryImp implements ExamService {
    @Autowired
    private ExamRepository examRepository;
    @Override
    public Page<Exam> findAllAndSearch(Pageable pageable, String search) {
       if (search == null || search.trim().isEmpty() ) {
           return examRepository.findAll(pageable);
       }
       String sr = search.trim();
       return examRepository.findAllAndSearch(pageable, search);
    }

    @Override
    public Exam addExam(ExamDTO examDTO) {
        Exam exam = Exam
                .builder()
                .title(examDTO.getTitle())
                .description(examDTO.getDescription())
                .build();
        return examRepository.save(exam);
    }
}
