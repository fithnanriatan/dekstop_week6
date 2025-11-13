/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Main;

/**
 *
 * @author NATA
 */
public class App {

    public static MenuView mv;

    public static void main(String[] args) {
        mv = new MenuView();
        
        LoginView login = new LoginView();
        login.setVisible(true);
    }
}
