package Hospital_Management_System.Repository;

import Hospital_Management_System.Entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient, Long> {
}