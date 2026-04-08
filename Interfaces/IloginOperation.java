package Interfaces;

import java.lang.*;

import javax.swing.JPasswordField;
import javax.swing.JTextField;

import Classes.*;

public interface IloginOperation {
    void matchAdmin(String Username, String pass);

    void matchUser(String Username, String pass);
}
