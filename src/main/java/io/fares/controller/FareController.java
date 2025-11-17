package io.fares.controller;

import io.fares.Enum.MenuEnum;
import io.fares.factory.MenuFactory;
import io.fares.interfacess.Menu.MenuInterface;
import io.fares.service.FareService;
import io.fares.util.Parse;

public class FareController {
    public void showMenuList(){
        FareService.showMenuMessage();
    }

    public int getChosenMenuNumber(String selectedMenu){
        return Parse.parseStringToInt(selectedMenu);
    }

    public void callOwnProcess(int selectedMenuNumber){
        // メニューのインスタンスをもってくる
        MenuEnum menuEnum = MenuEnum.fromCode(selectedMenuNumber);
        MenuInterface useMenuInterface = MenuFactory.createSelectedMenuInstance(menuEnum);
        // メニュー内容を実行
        useMenuInterface.execute();
    }
}
