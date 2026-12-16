package com.sukshma.verify.config;
import com.sukshma.verify.model.AppUser; import com.sukshma.verify.model.Role; import com.sukshma.verify.repository.UserRepository; import org.springframework.boot.CommandLineRunner; import org.springframework.context.annotation.*; import org.springframework.security.crypto.password.PasswordEncoder;
@Configuration public class DataInitializer {
 @Bean CommandLineRunner seed(UserRepository users,PasswordEncoder encoder){return args->{create(users,encoder,"admin@sukshma.in","System Administrator","9999999999","Admin@123",Role.ADMIN);create(users,encoder,"officer@sukshma.in","Verification Officer","9999999998","Officer@123",Role.OFFICER);};}
 private void create(UserRepository r,PasswordEncoder e,String email,String name,String phone,String pass,Role role){if(r.findByEmail(email).isEmpty()){AppUser u=new AppUser();u.setEmail(email);u.setFullName(name);u.setPhone(phone);u.setPassword(e.encode(pass));u.setRole(role);r.save(u);}}
}
