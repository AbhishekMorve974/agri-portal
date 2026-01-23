package com.pm.farm_backend.Service.AuthService;

import com.pm.farm_backend.Model.BankDetails;
import com.pm.farm_backend.Model.User;
import com.pm.farm_backend.Repositories.BankDetailsRepository;
import com.pm.farm_backend.Repositories.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class BankDetailsServiceImpl implements  BankDetailsService{
    @Autowired
    private BankDetailsRepository bankDetailsRepository;

    @Autowired
    private UserRepository userRepository;
    @Override
    public BankDetails createBankDetails(BankDetails bankDetails) {
        Long userId = bankDetails.getUser().getId();

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        bankDetails.setUser(user);

        return bankDetailsRepository.save(bankDetails);
    }

    public BankDetails getBankDetailsByUserId(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return bankDetailsRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Bank details not found for user"));
    }
}
