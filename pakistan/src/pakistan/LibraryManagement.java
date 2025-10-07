package pakistan;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame;



public class LibraryManagement extends JFrame implements ActionListener {
    // (Previous code remains unchanged)

    public LibraryManagement() {
        // (Previous code remains unchanged)
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addButton) {
            String[] book = new String[7];
            book[0] = textField1.getText();
            book[1] = textField2.getText();
            book[2] = textField3.getText();
            book[3] = textField4.getText();
            book[4] = textField5.getText();
            book[5] = textField6.getText();
            book[6] = textField7.getText();
            books.add(book);
            JOptionPane.showMessageDialog(this, "Book added successfully");
            clearFields();
        } else if (e.getSource() == viewButton) {
            // (Previous code remains unchanged)
        } else if (e.getSource() == editButton) {
            // (Previous code remains unchanged)
        } else if (e.getSource() == deleteButton) {
            // (Previous code remains unchanged)
        } else if (e.getSource() == clearButton) {
            clearFields();
        } else if (e.getSource() == exitButton) {
            System.exit(0);
        }
    }

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		
	}

    // (Previous code remains unchanged)
}
