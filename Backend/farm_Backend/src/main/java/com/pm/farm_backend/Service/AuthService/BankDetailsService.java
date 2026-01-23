package com.pm.farm_backend.Service.AuthService;

import com.pm.farm_backend.Model.BankDetails;

public interface BankDetailsService {
    BankDetails createBankDetails(BankDetails bankDetails);
    BankDetails getBankDetailsByUserId(Long userId);
}
