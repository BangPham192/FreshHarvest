package com.backend.FreshHarvest.controllers;

import com.backend.FreshHarvest.interfaces.ICheckOutController;
import com.backend.FreshHarvest.services.CheckOutService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CheckOutController extends BaseController implements ICheckOutController {
    private final CheckOutService checkoutService;

    @Autowired
    public CheckOutController(CheckOutService checkoutService) {
        this.checkoutService = checkoutService;
    }

    @Override
    public void checkout() {
        checkoutService.checkout(getCurrentUser().getUsername());
    }
}
