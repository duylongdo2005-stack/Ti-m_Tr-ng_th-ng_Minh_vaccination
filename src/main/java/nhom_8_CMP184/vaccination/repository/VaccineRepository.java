package nhom_8_CMP184.vaccination.repository;

import nhom_8_CMP184.vaccination.entity.Vaccine;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VaccineRepository extends JpaRepository<Vaccine, Long> {
}