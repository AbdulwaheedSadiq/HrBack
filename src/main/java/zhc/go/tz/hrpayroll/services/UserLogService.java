package zhc.go.tz.hrpayroll.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import zhc.go.tz.hrpayroll.model.UserLogs;
import zhc.go.tz.hrpayroll.repository.UserLogRepository;


import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class UserLogService {
  @Autowired
  private UserLogRepository logRepo;

  public UserLogs SaveLog(UserLogs u) {
    return (UserLogs) this.logRepo.save(u);
  }

  public List<UserLogs> GetAllLogs(Pageable pagerequest) {
    return this.logRepo.findAll(pagerequest).getContent();
  }

  public Optional<UserLogs> GetLogById(Long id) {
    return this.logRepo.findById(id);
  }

  public List<UserLogs> GetAllLogsByUser(Long user, Pageable page) {
    return this.logRepo.findByUserId(user, page);
  }

  public List<UserLogs> GetAllLogsByDate(LocalDate startDate, LocalDate endDate, Pageable page) {
    return this.logRepo.findByCreatedDateBetween(startDate, endDate, page);
  }

  public List<UserLogs> GetAllLogsByDateAndUser(Long userId, LocalDate startDate, LocalDate endDate, Pageable page) {
    return this.logRepo.findByUserIdAndCreatedDateBetween(userId, startDate, endDate, page);
  }

  public Long GetTotalCount() {
    return logRepo.count();
  }

  public Long GetTotalCountByUser(Long userId) {
    return logRepo.countByUserId(userId);
  }

  public Long GetTotalCountByUserAndDate(Long userId,LocalDate startDate, LocalDate endDate) {
    return logRepo.countByUserIdAndCreatedDateBetween(userId, startDate, endDate);
  }

  public Long GetTotalCountByDate(LocalDate startDate, LocalDate endDate) {
    return logRepo.countByCreatedDateBetween(startDate, endDate);
  }
}