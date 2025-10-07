package practice;

//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

import javax.swing.JLabel;

public class TitleThread extends Thread {
    String text;
    JLabel label;
    long sleepTime;

    TitleThread(String var1, JLabel var2, long var3) {
        this.label = var2;
        this.text = var1;
        this.sleepTime = var3;
    }

    public void run() {
        String var1 = new String();

        for(int var2 = 0; var2 < this.text.length(); ++var2) {
            var1 = var1 + this.text.charAt(var2);
            this.label.setText(var1);

            try {
                Thread.sleep(this.sleepTime);
            } catch (InterruptedException var4) {
            }
        }

    }
}
