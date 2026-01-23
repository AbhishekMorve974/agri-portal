package com.pm.farm_backend.Model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class BankDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;
    private String Account_Holder_Name;
    private String IFSCCode;
    private String Bank_Name;
    private String Branch;
   // private String UpiId;
   @OneToOne
   @JoinColumn(name = "user_id", nullable = false)
    private User user;

}
