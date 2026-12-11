package com.pcas.app;
import javax.swing.*;
public class Main {
 public static void main(String[] args){ SwingUtilities.invokeLater(()->{try{UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());}catch(Exception ignored){} new PetCareFrame().setVisible(true);});}
}