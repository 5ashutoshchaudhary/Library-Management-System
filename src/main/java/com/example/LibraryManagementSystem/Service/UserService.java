package com.example.LibraryManagementSystem.Service;

import com.example.LibraryManagementSystem.Dto.Request.UserRequestDTO;
import com.example.LibraryManagementSystem.Dto.Response.UserResponseDTO;
import com.example.LibraryManagementSystem.Entity.User;
import com.example.LibraryManagementSystem.Exception.ResourceNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.LibraryManagementSystem.Exception.ResourceAlreadyExistsException;
import com.example.LibraryManagementSystem.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional(readOnly = true)
   public UserResponseDTO createUser(UserRequestDTO req) {

       if(userRepository.existsByEmail(req.getEmail())){
           throw new ResourceAlreadyExistsException(
                   "User with this email already exists"
           );
       }

       if(userRepository.existsByUsername(req.getUsername())){
           throw new ResourceAlreadyExistsException(
                   "User with username already exists"
           );
       }

       User user = new User();
       user.setEmail(req.getEmail());
       user.setUsername(req.getUsername());
       user.setPassword(
               passwordEncoder.encode(req.getPassword())
       );

       User usr = userRepository.save(user);

       return mapToUserResponseDTO(usr);
   }

   @Transactional(readOnly = true)
   public UserResponseDTO updateUser(Long id,UserRequestDTO req) {
       User user = userRepository.findById(id)
               .orElseThrow(()->new ResourceNotFoundException(
                       "User with id " + id + " not found"
               ));

       user.setEmail(req.getEmail());
       user.setUsername(req.getUsername());

       User usr = userRepository.save(user);
       return mapToUserResponseDTO(usr);
   }

   @Transactional(readOnly = true)
   public UserResponseDTO getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException(
                        "User with id " + id + " not found"
                ));
        return mapToUserResponseDTO(user);
   }

    public List<UserResponseDTO> getAllUsers() {
        List<UserResponseDTO> users = userRepository.findAll()
                .stream()
                .map(this::mapToUserResponseDTO)
                .toList();
        return users;
    }

   @Transactional
   public void deleteUser(Long id){
        User user = userRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException(
                        "User with id " + id + " not found"
                ));
        userRepository.delete(user);
   }

   private UserResponseDTO mapToUserResponseDTO(User usr) {

       UserResponseDTO userResponseDTO = new UserResponseDTO();
       userResponseDTO.setId(usr.getId());
       userResponseDTO.setEmail(usr.getEmail());
       userResponseDTO.setUsername(usr.getUsername());

       userResponseDTO.setRole(usr.getRole());
       return userResponseDTO;
   }

}
