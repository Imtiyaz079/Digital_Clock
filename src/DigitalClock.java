package com.company;

import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Calendar;
import java.util.Date;

public class DigitalClock  implements  Runnable{

    JFrame f;
    Thread t=null;
    int hours=0, minutes=0, seconds=0;
    String timeString = "";
    JLabel b;

    JLabel dateLabel;
    Color[] colors ={Color.BLACK, Color.DARK_GRAY, new Color(25,25,112),new Color(0,51,102)};
    int colorIndex =0;

    DigitalClock(){
        f= new JFrame("Digital clock");
        t = new Thread(this);

        t.start();


        b= new JLabel("",SwingConstants.CENTER);
        b.setFont(new Font("Consolas", Font.BOLD,36 ));
        b.setForeground(Color.CYAN);
        b.setBounds(30,100,220,50);
        f= new JFrame("Digital Clock");
        f.getContentPane().setBackground(Color.BLACK);
        f.setSize(300, 250);
        f.setLayout(null);

        f.add(b);
        f.setVisible(true);


    }

    @Override
    public void run() {
        try {
            while (true) {

                Calendar cal = Calendar.getInstance();
                hours = cal.get(Calendar.HOUR_OF_DAY);
                if (hours > 12) hours -= 12;
                minutes = cal.get(Calendar.MINUTE);
                seconds = cal.get(Calendar.SECOND);

                SimpleDateFormat formatter = new SimpleDateFormat("hh:mm:ss a");
                Date date = cal.getTime();
                timeString = formatter.format(date);

//
                printTime();

                t.sleep(1000);
            }
        } catch (Exception e) {
        }
    }

    private void printLocalDate() {
    }

    private void printTime() {
        b.setText(timeString);
    }

    public static void main(String[] args) {
        new DigitalClock();
    }
}
