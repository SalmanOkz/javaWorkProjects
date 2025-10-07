package practice;

//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

import java.awt.Component;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import javax.swing.JOptionPane;

import org.w3c.dom.Node;

class Stack implements Scheduler {
    private Node top;
    File sourceFile;

    Stack() {
        this.top = null;
    }

    Stack(File var1) {
        this.sourceFile = var1;
        this.top = null;
    }

    public boolean isEmpty() {
        return this.top == null;
    }

    public Node peek() {
        if (this.isEmpty()) {
            throw new RuntimeException("StackUnderFlow");
        } else {
            return this.top;
        }
    }

    public void enqueue(Job var1) {
        Node var2 = new Node(var1);
        if (this.isEmpty()) {
            this.top = var2;
        } else {
            var2.next = this.top;
            this.top = var2;
        }

    }

    public Job dequeue() {
        if (this.isEmpty()) {
            throw new RuntimeException("StackUnderflow");
        } else {
            Job var1 = this.top.job;
            this.top = this.top.next;
            return var1;
        }
    }

    public String getRemainingProcesses() {
        Node var1 = this.top;
        String var2 = new String();
        if (this.isEmpty()) {
            return "";
        } else {
            while(var1 != null) {
                var2 = var2 + var1.job.processID + " ";
                var1 = var1.next;
            }

            return var2;
        }
    }

    public void allocateCPU(Job var1) {
        try {
            BufferedReader var2 = new BufferedReader(new FileReader(this.sourceFile));
            new String();

            while(var2.readLine() != null) {
            }

            String var4 = this.getRemainingProcesses();
        } catch (Exception var5) {
            JOptionPane.showMessageDialog((Component)null, "IO Error");
        }
    }
}
