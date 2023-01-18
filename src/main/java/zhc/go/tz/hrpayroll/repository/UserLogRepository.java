package zhc.go.tz.hrpayroll.repository;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import zhc.go.tz.hrpayroll.model.UserLogs;


import java.time.LocalDate;
import java.util.List;

@Repository
public interface UserLogRepository extends JpaRepository<UserLogs, Long> {
  List<UserLogs> findByUserId(Long userId, Pageable page);

  Long countByUserId(Long userId);

  List<UserLogs> findByCreatedDateBetween(LocalDate startDate, LocalDate endDate, Pageable page);

  Long countByCreatedDateBetween(LocalDate startDate, LocalDate endDate);

  List<UserLogs> findByUserIdAndCreatedDateBetween(Long userId, LocalDate startDate, LocalDate endDate, Pageable page);

  Long countByUserIdAndCreatedDateBetween(Long userId, LocalDate startDate, LocalDate endDate);
}
