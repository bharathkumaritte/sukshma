package com.sukshma.verify.controller;
import com.sukshma.verify.model.*;import com.sukshma.verify.repository.UserRepository;import jakarta.validation.constraints.*;import org.springframework.security.crypto.password.PasswordEncoder;import org.springframework.stereotype.Controller;import org.springframework.ui.Model;import org.springframework.web.bind.annotation.*;
@Controller public class AuthController {
 private final UserRepository users;private final PasswordEncoder encoder;public AuthController(UserRepository u,PasswordEncoder e){users=u;encoder=e;}
 @GetMapping("/login") public String login(){return "login";} @GetMapping("/register") public String register(){return "register";}
 @PostMapping("/register") public String register(@RequestParam String fullName,@RequestParam String email,@RequestParam String phone,@RequestParam String password,Model model){if(users.findByEmail(email).isPresent()){model.addAttribute("error","Email is already registered");return "register";}if(password.length()<8){model.addAttribute("error","Password must contain at least 8 characters");return "register";}AppUser u=new AppUser();u.setFullName(fullName);u.setEmail(email.toLowerCase().trim());u.setPhone(phone);u.setPassword(encoder.encode(password));u.setRole(Role.CUSTOMER);users.save(u);return "redirect:/login?registered";}
}
