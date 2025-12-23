package com.deep.service.serviceImpl;

import com.deep.entity.UserDetails;
import com.deep.exception.ConflictException;
import com.deep.exception.ResourceNotFoundException;
import com.deep.repository.UserRepository;
import com.deep.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails createUser(UserDetails userDetails) {
//        if (userDetails.getUserEmail().isBlank() || userDetails.getUserEmail().isEmpty())
//            System.out.println("Email Id is mandatory !");

        if (userRepository.existsByUserEmail(userDetails.getUserEmail())){
            throw new ConflictException("Email already existes: "+ userDetails.getUserEmail());
        }

        return userRepository.save(userDetails);
    }

    @Override
    public List<UserDetails> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public UserDetails getUserById(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(()->new ResourceNotFoundException("User not found with Id: "+userId));
    }


    @Override
    @Transactional
    public UserDetails updateUser(Long userId, UserDetails userDetails) {

        UserDetails existingUser = userRepository.findById(userId)
                .orElseThrow(()-> new ResourceNotFoundException("User not found: "+userId)
        );

        // Prevent email duplication
        if (!existingUser.getUserEmail().equals(userDetails.getUserEmail()) &&
        userRepository.existsByUserEmail(userDetails.getUserEmail())){
            throw new ConflictException("Email already exist: "+userDetails.getUserEmail());
        }

        existingUser.setUserFullName(userDetails.getUserFullName());
        existingUser.setUserMoNo(userDetails.getUserMoNo());
        existingUser.setUserEmail(userDetails.getUserEmail());
        existingUser.setUserAddress(userDetails.getUserAddress());

        return existingUser;
    }

    @Override
    public void deleteUser(Long userId) {
        UserDetails existingUser = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: "+userId));
        userRepository.deleteById(userId);
    }

}
