package io.fares.interfacess.Menu;

import io.fares.controller.LoginController;

public class LogoutMenu implements MenuInterface{
    public void execute(){
        LoginController controller = new LoginController();
        controller.logout();
    }
}
