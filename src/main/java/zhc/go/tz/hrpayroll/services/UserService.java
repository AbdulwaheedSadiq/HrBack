package zhc.go.tz.hrpayroll.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import zhc.go.tz.hrpayroll.enums.UserRoleEnum;
import zhc.go.tz.hrpayroll.enums.UserStatusEnum;
import zhc.go.tz.hrpayroll.enums.ZoneEnum;
import zhc.go.tz.hrpayroll.model.ApplicationUser;
import zhc.go.tz.hrpayroll.repository.UserRepository;


import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepo;


    public ApplicationUser SaveUser(ApplicationUser user){
        return userRepo.save(user);
    }

    public Optional<ApplicationUser> GetUserByEmail(String email){
        return userRepo.findByEmail(email);
    }

    public List<ApplicationUser> GetAllUsers(Pageable pagerequest) {
        return userRepo.findAll(pagerequest).getContent();
    }

    public Optional<ApplicationUser> GetUserById(Long id){
        return userRepo.findById(id);
    }

    public List<ApplicationUser> GetAllUserByZone(ZoneEnum zone, Pageable page) {
        return userRepo.findByZone(zone,page);
    }

    public List<ApplicationUser> GetAllUserByStatus(UserStatusEnum status,Pageable page) {
        return userRepo.findByUserStatus(status,page);
    }

    public List<ApplicationUser> GetAllUserByRole(UserRoleEnum role,Pageable page) {
        return userRepo.findByUserRole(role,page);
    }

    public List<ApplicationUser> GetAllUserByRoleAndZone(UserRoleEnum role,ZoneEnum zone,Pageable page) {
        return userRepo.findByUserRoleAndZone(role,zone,page);
    }

    public List<ApplicationUser> GetAllUserByRoleAndStatus(UserRoleEnum role,UserStatusEnum status,Pageable page) {
        return userRepo.findByUserRoleAndUserStatus(role,status,page);
    }


    public List<ApplicationUser> GetAllUserByRoleAndStatusAndZone(UserRoleEnum role,UserStatusEnum status,ZoneEnum zone,Pageable page) {
        return userRepo.findByUserRoleAndZoneAndUserStatus(role,zone,status,page);
    }


    public Long totalUsers(){
        return userRepo.count();
    }

    public Long totalUserByZone(ZoneEnum zone){
        return userRepo.countByZone(zone);
    }

    public Long totalUserByRole(UserRoleEnum role){
        return userRepo.countByUserRole(role);
    }

    public Long totalUserByRoleAndZone(UserRoleEnum role,ZoneEnum zone){
        return userRepo.countByUserRoleAndZone(role,zone);
    }

    public Long totalUserByStatus(UserStatusEnum status){
        return userRepo.countByUserStatus(status);
    }


    public Long GetTotalCount() {
        return userRepo.count();
    }

    public Long GetTotalCountByZone(ZoneEnum zone){
        return userRepo.countByZone(zone);
    }

    public Long GetTotalCountByRole(UserRoleEnum role){
        return userRepo.countByUserRole(role);
    }

    public Long GetTotalCountByRoleAndZone(UserRoleEnum role,ZoneEnum zone){
        return userRepo.countByUserRoleAndZone(role, zone);
    }

    public Long GetTotalCountByRoleAndZoneAndStatus(UserRoleEnum role,ZoneEnum zone,UserStatusEnum status){
        return userRepo.countByUserRoleAndZoneAndUserStatus(role, zone, status);
    }

    public Long GetTotalCountByRoleAndStatus(UserRoleEnum role, UserStatusEnum status){
        return userRepo.countByUserRoleAndUserStatus(role,status);
    }

    public Long GetTotalCountByStatus(UserStatusEnum status){
        return userRepo.countByUserStatus(status);
    }

    public Long GetTotalCountByStatusAndZone(UserStatusEnum status, ZoneEnum zone){
        return userRepo.countByUserStatusAndZone(status,zone);
    }

}
