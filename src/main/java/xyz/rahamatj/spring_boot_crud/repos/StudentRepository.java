package xyz.rahamatj.spring_boot_crud.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import xyz.rahamatj.spring_boot_crud.models.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
