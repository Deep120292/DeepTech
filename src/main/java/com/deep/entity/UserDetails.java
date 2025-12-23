package com.deep.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;
    private String userFullName;
    private String userMoNo;
    private String userEmail;
    private String userAddress;

    @Override
    public String toString() {
        return "UserDetails{" +
                "userId=" + userId +
                ", userFullName='" + userFullName + '\'' +
                ", userMoNo='" + userMoNo + '\'' +
                ", userEmail='" + userEmail + '\'' +
                ", userAddress='" + userAddress + '\'' +
                '}';
    }
}
