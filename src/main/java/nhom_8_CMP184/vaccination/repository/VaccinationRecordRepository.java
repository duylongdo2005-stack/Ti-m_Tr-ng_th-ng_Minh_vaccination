package nhom_8_CMP184.vaccination.repository;

import nhom_8_CMP184.vaccination.entity.VaccinationRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VaccinationRecordRepository
        extends JpaRepository<VaccinationRecord, Long> {
}