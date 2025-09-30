package demo.src.main.java.com.prgi.Service;

import com.prgi.model.Registration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
interface RegistrationRepository extends JpaRepository<Registration, Long> {
    boolean existsByTitleName(String titleName);
}
