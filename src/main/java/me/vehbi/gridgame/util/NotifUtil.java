package me.vehbi.gridgame.util;
import javax.swing.JOptionPane;
import java.awt.*;
import java.awt.TrayIcon.MessageType;

public final class NotifUtil {
    public static void showMsgDialog(String message, String title, int messageType) {
        new Thread(() -> JOptionPane.showMessageDialog(null, message, title, messageType)).start();
    }
    public static void showError(String message) {
        showMsgDialog(message, "Error", JOptionPane.ERROR_MESSAGE);
    }

//    public static void showInfo(String message) {
//        showMsgDialog(message, "Info", JOptionPane.INFORMATION_MESSAGE);
//    }

//    public static void showWarning(String message) {
//        showMsgDialog(message, "Warning", JOptionPane.WARNING_MESSAGE);
//    }

    public static void showSuccess(String message) {
        showMsgDialog(message, "Success", JOptionPane.PLAIN_MESSAGE);
    }

//    public static boolean showConfirm(String message) {
//        return JOptionPane.showConfirmDialog(null, message, "Confirm", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
//    }
//
    public static String showInput(String message) {
        return JOptionPane.showInputDialog(null, message, "Input", JOptionPane.PLAIN_MESSAGE);
    }

}