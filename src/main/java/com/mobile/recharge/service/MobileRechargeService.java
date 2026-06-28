package com.mobile.recharge.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.mobile.recharge.exception.MobileRechargeNotFoundException;
import com.mobile.recharge.model.MobileRecharge;

@Service
public class MobileRechargeService{

    List<MobileRecharge> mobileRecharges = new ArrayList<>(List.of(
            new MobileRecharge(101,"9876543210","Jio",299.0,"Prepaid"),
            new MobileRecharge( 102,"9123456789","Airtel",399.0,"Prepaid"),
            new MobileRecharge(103,"9988776655","Vi",499.0,"Postpaid")
    ));

    public List<MobileRecharge> getAllRecharges(){
        if (mobileRecharges.isEmpty()) {
            throw new MobileRechargeNotFoundException("No Mobile Recharges Available");
        }
        return mobileRecharges;
    }
    
    public MobileRecharge getRechargeById(int rechargeId){
        return mobileRecharges.stream()
                .filter(mobileRecharge ->mobileRecharge.getRechargeId() == rechargeId)
                .findFirst()
                .orElseThrow(() ->new MobileRechargeNotFoundException("Recharge ID Not Found : " + rechargeId));
    }

    public MobileRecharge addRecharge(MobileRecharge mobileRecharge){
        boolean rechargeExists = mobileRecharges.stream()
                .anyMatch(recharge ->recharge.getRechargeId().equals(mobileRecharge.getRechargeId()));
        if (rechargeExists){
            throw new IllegalArgumentException("Recharge ID Already Exists : "+ mobileRecharge.getRechargeId());
        }
        mobileRecharges.add(mobileRecharge);
        return mobileRecharge;
    }

    public MobileRecharge updateRecharge(int rechargeId,MobileRecharge updatedMobileRecharge){
        MobileRecharge existingMobileRecharge =getRechargeById(rechargeId);
        existingMobileRecharge.setMobileNumber(updatedMobileRecharge.getMobileNumber());
        existingMobileRecharge.setOperator(updatedMobileRecharge.getOperator());
        existingMobileRecharge.setAmount(updatedMobileRecharge.getAmount());
        existingMobileRecharge.setPlanType(updatedMobileRecharge.getPlanType());
        return existingMobileRecharge;
    }

    public MobileRecharge patchRecharge(int rechargeId,MobileRecharge updatedMobileRecharge){
        MobileRecharge existingMobileRecharge = getRechargeById(rechargeId);

        if (updatedMobileRecharge.getMobileNumber() != null){
            existingMobileRecharge.setMobileNumber(updatedMobileRecharge.getMobileNumber());
        }
        if (updatedMobileRecharge.getOperator() != null){
            existingMobileRecharge.setOperator(updatedMobileRecharge.getOperator());
        }
        if (updatedMobileRecharge.getAmount() != null){
            existingMobileRecharge.setAmount(updatedMobileRecharge.getAmount());
        }
        if (updatedMobileRecharge.getPlanType() != null) {existingMobileRecharge.setPlanType(
                    updatedMobileRecharge.getPlanType());
        }
        return existingMobileRecharge;
    }

    public String deleteRecharge(int rechargeId){
        MobileRecharge existingMobileRecharge =getRechargeById(rechargeId);
        mobileRecharges.remove(existingMobileRecharge);
        return "Mobile Recharge Deleted Successfully";
    }

}