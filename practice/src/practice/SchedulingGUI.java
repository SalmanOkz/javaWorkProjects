package practice;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;
import java.util.Random;
import java.util.logging.Level;
import java.util.logging.Logger;

// Placeholder for Job class
class Job {
    public Job(String processName, long burstTime, long arrivalTime, long startTime) {
        // Your Job class implementation
    }
}

// Placeholder for CalcSimulation class
class CalcSimulation {
    public CalcSimulation(Job[] jobs, int numOfProcesses, String sourcePath, String selectedAlgo) {
        // Your CalcSimulation class implementation
    }

    public void start() {
        // Your start method implementation
    }
}

public class SchedulingGUI extends JFrame {
    private String[] algorithms = {"FCFS", "Round Robin", "Shortest Job First", "Priority Scheduling"};
    private String sourcePath = "";
    public static int NUM_OF_PROCESSES = 0;
    static String selectedAlgo = "";
    private JButton browseButton;
    private JButton teamInfoButton;
    private JComboBox<String> algorithmComboBox;
    private JTextField processesTextField;
    private JButton startButton;

    public SchedulingGUI() {
        initComponents();
        setTitle("CPU Scheduling Simulator");
        algorithmComboBox.setModel(new DefaultComboBoxModel<>(algorithms));
        addWindowListener(new MyWindowListener());
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        browseButton = new JButton("Browse");
        teamInfoButton = new JButton("Team Info");
        algorithmComboBox = new JComboBox<>();
        processesTextField = new JTextField();
        startButton = new JButton("Start");

        getContentPane().setLayout(new GridLayout(6, 2));

        getContentPane().add(new JLabel("Algorithm:"));
        getContentPane().add(algorithmComboBox);

        getContentPane().add(new JLabel("# of Processes:"));
        getContentPane().add(processesTextField);

        getContentPane().add(new JLabel("Source:"));
        getContentPane().add(browseButton);

        getContentPane().add(new JLabel());
        getContentPane().add(startButton);

        getContentPane().add(new JLabel());
        getContentPane().add(teamInfoButton);

        browseButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    browseButtonActionPerformed(e);
                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(null, "Error selecting file: " + ex.getMessage());
                }
            }
        });

        startButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    startButtonActionPerformed(e);
                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(null, "Error starting simulation: " + ex.getMessage());
                }
            }
        });

        teamInfoButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null, "Developers:\n\nAmmar Ahmed, BSCS-IV.\nSuraksha Sadhwani, BSCS-IV.");
            }
        });
    }

    private void browseButtonActionPerformed(ActionEvent e) throws Exception {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.showOpenDialog(null);
        File selectedFile = fileChooser.getSelectedFile();
        if (selectedFile != null) {
            sourcePath = selectedFile.getAbsolutePath();
        }
    }

    private void startButtonActionPerformed(ActionEvent e) throws Exception {
        int processes = Integer.parseInt(processesTextField.getText());
        if (sourcePath.isEmpty()) {
            JOptionPane.showMessageDialog(null, "ERROR: Please input the source of computation");
        } else if (processes <= 0 || processes > 10) {
            JOptionPane.showMessageDialog(null, "ERROR: Please input a valid number of processes (0 < N <= 10)");
        } else {
            selectedAlgo = algorithmComboBox.getSelectedItem().toString();
            NUM_OF_PROCESSES = processes;

            Job[] jobs = new Job[NUM_OF_PROCESSES];
            Random random = new Random();

            for (int i = 1; i <= NUM_OF_PROCESSES; ++i) {
                String processName = "P" + i;
                long burstTime = (long) ((random.nextInt(9) + 1) * 300);
                long arrivalTime = (long) ((random.nextInt(3) + 1) * 100);
                long startTime = System.nanoTime();
                Job job = new Job(processName, burstTime, arrivalTime, startTime);
                jobs[i - 1] = job;
            }

            CalcSimulation simulation = new CalcSimulation(jobs, NUM_OF_PROCESSES, sourcePath, selectedAlgo);
            simulation.start();
            dispose();
        }
    }

    private class MyWindowListener extends WindowAdapter {
        public void windowOpened(WindowEvent e) {
            // TitleThread implementation goes here, or you can remove the reference if not needed
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | UnsupportedLookAndFeelException e) {
            Logger.getLogger(SchedulingGUI.class.getName()).log(Level.SEVERE, null, e);
        }

        EventQueue.invokeLater(() -> new SchedulingGUI().setVisible(true));
    }
}
