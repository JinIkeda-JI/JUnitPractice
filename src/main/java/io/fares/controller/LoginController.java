package io.fares.controller;

import io.fares.service.LoginService;

public class LoginController {

    public void login(){
        LoginService.showLoginMessage();
    }

    public void logout(){
        LoginService.showLogoutMessage();
    }
}
