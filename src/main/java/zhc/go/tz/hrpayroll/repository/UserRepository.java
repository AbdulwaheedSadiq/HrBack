package zhc.go.tz.hrpayroll.repository;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import zhc.go.tz.hrpayroll.enums.UserRoleEnum;
import zhc.go.tz.hrpayroll.enums.UserStatusEnum;
import zhc.go.tz.hrpayroll.enums.ZoneEnum;
import zhc.go.tz.hrpayroll.model.ApplicationUser;


import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<ApplicationUser, Long> {
    Optional<ApplicationUser> findByEmail(String email);

    List<ApplicationUser> findByZone(ZoneEnum zone, Pageable page);

    Long countByZone(ZoneEnum zone);

    List<ApplicationUser> findByUserStatus(UserStatusEnum status, Pageable page);

    Long countByUserStatus(UserStatusEnum status);

    List<ApplicationUser> findByUserRole(UserRoleEnum role, Pageable page);

    Long countByUserRole(UserRoleEnum role);

    List<ApplicationUser> findByUserRoleAndUserStatus(UserRoleEnum role, UserStatusEnum status, Pageable page);

    Long countByUserRoleAndUserStatus(UserRoleEnum role, UserStatusEnum status);

    List<ApplicationUser> findByUserRoleAndZone(UserRoleEnum role, ZoneEnum zone, Pageable page);

    Long countByUserRoleAndZone(UserRoleEnum role, ZoneEnum zone);

    List<ApplicationUser> findByUserRoleAndZoneAndUserStatus(UserRoleEnum role, ZoneEnum zone,
                                                             UserStatusEnum status, Pageable page);

    Long countByUserRoleAndZoneAndUserStatus(UserRoleEnum role, ZoneEnum zone,
                                             UserStatusEnum status);

    Long countByUserStatusAndZone(UserStatusEnum status, ZoneEnum zone);

}
