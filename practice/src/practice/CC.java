package practice;

//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

class SchedulingGUI$WindowListener extends WindowAdapter {
    private SchedulingGUI$WindowListener(SchedulingGUI var1) {
        this.this$0 = var1;
    }

    public void windowOpened(WindowEvent var1) {
        TitleThread var2 = new TitleThread("Simulation", this.this$0.jLabel1, 200L);
        var2.start();
    }
}
