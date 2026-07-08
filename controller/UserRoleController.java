package online_exam_platform.controller;

import online_exam_platform.entity.UserRole;
import online_exam_platform.service.UserRoleService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user-roles")
@CrossOrigin("*")
public class UserRoleController {

    private final UserRoleService userRoleService;

    public UserRoleController(UserRoleService userRoleService) {
        this.userRoleService = userRoleService;
    }

    // Assign Role
    @PostMapping("/{userId}/{roleId}")
    public UserRole assignRole(@PathVariable Long userId,
                               @PathVariable Long roleId) {

        return userRoleService.assignRole(userId, roleId);

    }

    // Get Roles of User
    @GetMapping("/{userId}")
    public List<UserRole> getUserRoles(@PathVariable Long userId) {

        return userRoleService.getRolesByUser(userId);

    }

}