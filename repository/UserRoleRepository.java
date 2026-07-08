package online_exam_platform.repository;

import online_exam_platform.entity.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRoleRepository extends JpaRepository<UserRole, Long> {

    List<UserRole> findByUserUserId(Long userId);

    List<UserRole> findByRoleRoleId(Long roleId);

}