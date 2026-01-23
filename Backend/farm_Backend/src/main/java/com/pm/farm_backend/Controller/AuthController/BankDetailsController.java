package com.pm.farm_backend.Controller.AuthController;

import com.pm.farm_backend.Model.BankDetails;
import com.pm.farm_backend.Service.AuthService.BankDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/farmer/bankdetails")
public class BankDetailsController {

    @Autowired
    private BankDetailsService bankDetailsService;

    @PostMapping
    public ResponseEntity<BankDetails> createBankDetails(
            @RequestBody BankDetails bankDetails) {

        BankDetails saved = bankDetailsService.createBankDetails(bankDetails);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<BankDetails> getBankDetailsByUser(@PathVariable Long userId) {
        BankDetails bankDetails = bankDetailsService.getBankDetailsByUserId(userId);
        return ResponseEntity.ok(bankDetails);
    }

}
