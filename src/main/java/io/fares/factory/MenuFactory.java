package io.fares.factory;

import io.fares.Enum.MenuEnum;
import io.fares.interfacess.Menu.LogoutMenu;
import io.fares.interfacess.Menu.MenuInterface;
import io.fares.interfacess.Menu.ResistDetailMenu;
import io.fares.interfacess.Menu.ShowDetailMenu;
import io.fares.interfacess.Menu.ShowTotalMenu;
import io.fares.message.exception.SystemException;

public class MenuFactory {
    public static MenuInterface createSelectedMenuInstance(MenuEnum menuEnum){
        switch(menuEnum){
            case RESIST_DETAIL:
                return new ResistDetailMenu();
            case SHOW_DETAIL:
                return new ShowDetailMenu();
            case SHOW_TOTAL:
                return new ShowTotalMenu();
            case LOGOUT:
                return new LogoutMenu();
            default:
                throw new SystemException("有効な数値を入力してください。");
        }
    }
}
