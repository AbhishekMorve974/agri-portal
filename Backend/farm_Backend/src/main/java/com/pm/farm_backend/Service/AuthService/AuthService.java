package com.pm.farm_backend.Service.AuthService;

import com.pm.farm_backend.Dto.LoginRequest;
import com.pm.farm_backend.Dto.authDto.BuyerSignupRequest;
import com.pm.farm_backend.Dto.authDto.FarmerSignupRequest;
import com.pm.farm_backend.Model.FarmerProfile;
import com.pm.farm_backend.Model.User;
import com.pm.farm_backend.Repositories.FarmerProfileRepository;
import com.pm.farm_backend.Repositories.UserRepository;
import com.pm.farm_backend.Security.Util.JwtService;
import com.pm.farm_backend.Security.model.CustomUserDetails;
import com.pm.farm_backend.enums.AccountStatus;
import com.pm.farm_backend.enums.Role;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private FarmerProfileRepository farmerRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private AuthenticationManager authenticationManager;

    public void registerFarmer(FarmerSignupRequest dto) {

        if (userRepository.findByEmail(dto.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        User user = new User();
        user.setFullName(dto.getFullName());
        user.setEmail(dto.getEmail());
        user.setPhone(dto.getPhone());
        user.setLocation(dto.getLocation());
        user.setPasswordHash(passwordEncoder.encode(dto.getPassword()));
        user.setRole(Role.FARMER);
        user.setStatus(AccountStatus.PENDING); // APPROVAL REQUIRED

        User savedUser = userRepository.save(user);

        FarmerProfile profile = new FarmerProfile();
        profile.setUser(savedUser);
        profile.setFarmSize(dto.getFarmSize());
        profile.setFarmType(dto.getFarmType());
        profile.setSoilType(dto.getSoilType());
        profile.setIrrigationType(dto.getIrrigationType());
        profile.setExperienceYears(dto.getExperienceYears());

        farmerRepo.save(profile);
    }

    public void registerBuyer(BuyerSignupRequest dto) {

        if (userRepository.findByEmail(dto.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        User user = new User();
        user.setFullName(dto.getFullName());
        user.setEmail(dto.getEmail());
        user.setPhone(dto.getPhone());
        user.setLocation(dto.getLocation());
        user.setPasswordHash(passwordEncoder.encode(dto.getPassword()));
        user.setRole(Role.BUYER);
        user.setStatus(AccountStatus.ACTIVE); // NO APPROVAL

        userRepository.save(user);
    }

    public String login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()));

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        return jwtService.generateToken(new CustomUserDetails(user));
    }
}
