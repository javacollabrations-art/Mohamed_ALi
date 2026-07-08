package online_exam_platform.controller;

import online_exam_platform.entity.User;
import online_exam_platform.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    // Create User
    @PostMapping
    public User createUser(@RequestBody User user){
        return userService.createUser(user);
    }

    // Get All Users
    @GetMapping
    public List<User> getAllUsers(){
        return userService.getAllUsers();
    }

    // Get User By ID
    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id){
        return userService.getUserById(id);
    }

    // Update User
    @PutMapping("/{id}")
    public User updateUser(@PathVariable Long id,
                           @RequestBody User user){

        return userService.updateUser(id,user);

    }

    // Delete User
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id){

        userService.deleteUser(id);

        return "User deleted successfully.";

    }

}