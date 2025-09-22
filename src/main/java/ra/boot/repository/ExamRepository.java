package ra.boot.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ra.boot.model.entity.Exam;
@Repository
public interface ExamRepository extends JpaRepository<Exam, Long> {
   @Query(value = """
select e from Exam e where (:search is null or trim(:search) = ''
or lower(e.title) like lower(concat('%',:search,'%')))
""",
   countQuery = """
select count(e) from Exam e
 where (:search is null or trim(:search) = ''
 or lower(e.title ) like lower(concat('%',:search,'%')))
 """)
    Page<Exam> findAllAndSearch(Pageable pageable,@Param("search") String search);
}
