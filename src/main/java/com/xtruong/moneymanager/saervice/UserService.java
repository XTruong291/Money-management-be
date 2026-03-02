package com.xtruong.moneymanager.saervice;

import com.xtruong.moneymanager.dto.AuthRequest;
import com.xtruong.moneymanager.entity.User;
import com.xtruong.moneymanager.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.mindrot.jbcrypt.BCrypt;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    //register
    public User register(AuthRequest request){
        Optional<User> existingUser = userRepository.findByUsername(request.getUsername());
        if (existingUser.isPresent()){
            throw new RuntimeException("ten dang nhap da ton tai!");
        }

        String hashedPassword = BCrypt.hashpw(request.getPassword(), BCrypt.gensalt());

        //new user
        User newUser = new User();
        newUser.setUsername(request.getUsername());
        newUser.setPassword(hashedPassword);

        return userRepository.save(newUser);
    }
    //login

    public User login(AuthRequest request){
        User user = userRepository.findByUsername(request.getUsername()).orElseThrow(()->new RuntimeException("sai ten dang nhap hoan mat khau"));

        if (!BCrypt.checkpw(request.getPassword() , user.getPassword())){
            throw new RuntimeException("sai ten dang nhap hoac mat khau");
        }
        return user;
    }
}
