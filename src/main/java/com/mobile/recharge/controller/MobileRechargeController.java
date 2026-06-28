package com.mobile.recharge.controller;

import java.util.List;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mobile.recharge.model.MobileRecharge;
import com.mobile.recharge.service.MobileRechargeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/recharges")
@Validated
public class MobileRechargeController {
    private final MobileRechargeService mobileRechargeService;

    public MobileRechargeController(MobileRechargeService mobileRechargeService) {
        this.mobileRechargeService = mobileRechargeService;
    }

    @GetMapping
    public List<MobileRecharge> getAllRecharges(){
        return mobileRechargeService.getAllRecharges();
    }

    @GetMapping("/{rechargeId}")
    public MobileRecharge getRechargeById(@PathVariable int rechargeId){
        return mobileRechargeService.getRechargeById(rechargeId);
    }

    @PostMapping
    public MobileRecharge addRecharge(@Valid @RequestBody MobileRecharge mobileRecharge){
        return mobileRechargeService.addRecharge(mobileRecharge);
    }

    @PutMapping("/{rechargeId}")
    public MobileRecharge updateRecharge(@PathVariable int rechargeId,@Valid @RequestBody MobileRecharge updatedMobileRecharge){
        return mobileRechargeService.updateRecharge(rechargeId,updatedMobileRecharge);
    }
    
    @PatchMapping("/{rechargeId}")
    public MobileRecharge patchRecharge( @PathVariable int rechargeId, @RequestBody MobileRecharge updatedMobileRecharge){
        return mobileRechargeService.patchRecharge(rechargeId, updatedMobileRecharge);
    }

    @DeleteMapping("/{rechargeId}")
    public String deleteRecharge( @PathVariable int rechargeId){
        return mobileRechargeService.deleteRecharge(rechargeId);
    }

}