package com.sukshma.verify.config;
import com.sukshma.verify.repository.UserRepository; import org.springframework.context.annotation.*; import org.springframework.security.authentication.dao.DaoAuthenticationProvider; import org.springframework.security.config.annotation.web.builders.HttpSecurity; import org.springframework.security.core.userdetails.UserDetailsService; import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder; import org.springframework.security.crypto.password.PasswordEncoder; import org.springframework.security.web.SecurityFilterChain;
@Configuration public class SecurityConfig {
 @Bean PasswordEncoder passwordEncoder(){return new BCryptPasswordEncoder();}
 @Bean UserDetailsService userDetailsService(UserRepository users){return email->users.findByEmail(email).orElseThrow(()->new org.springframework.security.core.userdetails.UsernameNotFoundException("User not found"));}
 @Bean DaoAuthenticationProvider authenticationProvider(UserDetailsService uds,PasswordEncoder encoder){DaoAuthenticationProvider p=new DaoAuthenticationProvider();p.setUserDetailsService(uds);p.setPasswordEncoder(encoder);return p;}
 @Bean SecurityFilterChain filterChain(HttpSecurity http,DaoAuthenticationProvider provider)throws Exception{
  http.authenticationProvider(provider).authorizeHttpRequests(a->a.requestMatchers("/","/register","/login","/css/**","/js/**","/certificates/verify/**","/verify","/error","/error/**").permitAll().requestMatchers("/admin/**").hasRole("ADMIN").requestMatchers("/officer/**").hasRole("OFFICER").requestMatchers("/customer/**").hasRole("CUSTOMER").anyRequest().authenticated()).formLogin(f->f.loginPage("/login").defaultSuccessUrl("/dashboard",true).permitAll()).logout(l->l.logoutSuccessUrl("/login?logout").permitAll()).exceptionHandling(e->e.accessDeniedPage("/error/403")); return http.build();
 }
}
