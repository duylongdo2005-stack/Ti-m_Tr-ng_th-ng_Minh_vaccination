package nhom_8_CMP184.vaccination.repository;

import nhom_8_CMP184.vaccination.entity.Person;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonRepository
        extends JpaRepository<Person, Long> {
}