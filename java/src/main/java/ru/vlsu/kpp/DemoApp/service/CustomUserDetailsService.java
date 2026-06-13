package ru.vlsu.kpp.DemoApp.service;

import java.util.ArrayList;
import java.util.Collections;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import ru.vlsu.kpp.DemoApp.model.Merchants;
import ru.vlsu.kpp.DemoApp.model.User;
import ru.vlsu.kpp.DemoApp.model.Admin;
import ru.vlsu.kpp.DemoApp.repository.MerchantsRepository;
import ru.vlsu.kpp.DemoApp.repository.UserRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;
    private final MerchantsRepository merchantsRepository;

    public CustomUserDetailsService(UserRepository userRepository, MerchantsRepository merchantsRepository) {
        this.userRepository = userRepository;
        this.merchantsRepository = merchantsRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String subject) throws UsernameNotFoundException {
        // 只处理基于ID的token格式
        if (subject.startsWith("USER_ID_")) {
            try {
                int userId = Integer.parseInt(subject.substring(8));
                User user = userRepository.findById(userId);
                if (user == null) {
                    throw new UsernameNotFoundException("User not found with ID: " + subject);
            }
            return new org.springframework.security.core.userdetails.User(
                subject,
                user.getPassword(),
                Collections.singletonList(new SimpleGrantedAuthority("ROLE_USER")));
            } catch (NumberFormatException e) {
                throw new UsernameNotFoundException("Invalid user ID format: " + subject);
            }
        }
        // 管理员token (ADMIN_ID_xxx)
        else if (subject.startsWith("ADMIN_ID_")) {
            try {
                int adminId = Integer.parseInt(subject.substring(9));
                Admin admin = userRepository.findByIdAdmin(adminId);
                if (admin == null) {
                    throw new UsernameNotFoundException("Admin not found with ID: " + adminId);
                }
                return new org.springframework.security.core.userdetails.User(
                    subject,
                    admin.getPassword(),
                    Collections.singletonList(new SimpleGrantedAuthority("ROLE_ADMIN")));
            } catch (NumberFormatException e) {
                throw new UsernameNotFoundException("Invalid admin ID format: " + subject);
            }
        }
        // 商户token保持不变
        else if (subject.startsWith("MERCHANT_")) {
                Merchants merchant = merchantsRepository.findByUsername(subject.substring(9));
                if (merchant == null) {
                    throw new UsernameNotFoundException("Merchant not found");
            }
        }
        
        throw new UsernameNotFoundException("Invalid token format: " + subject);
    }
}
