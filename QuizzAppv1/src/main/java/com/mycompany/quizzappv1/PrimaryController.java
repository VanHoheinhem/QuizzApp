package com.mycompany.quizzappv1;

import com.mtk.utils.MyAlertSingleton;
import javafx.event.ActionEvent;
import javafx.scene.control.Alert;


public class PrimaryController {
    public void mangeQuestions(ActionEvent e){
        MyAlertSingleton.getInstance().showMsg("[mangeQuestions] Coming soon...");
    }
    
    public void practice(ActionEvent e){
       MyAlertSingleton.getInstance().showMsg("[practice] Coming soon...");
    }
    
    public void exam(ActionEvent e){
        MyAlertSingleton.getInstance().showMsg("[exam] Coming soon...");
    }
   
}
