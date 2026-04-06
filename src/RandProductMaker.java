import javax.swing.*;
import java.awt.*;
import java.io.*;

public class RandProductMaker extends JFrame {
    private JTextField nameField, descField, idField, costField, countField;
    private RandomAccessFile raf;
    private int recordCount = 0;

    public RandProductMaker() {
        setTitle("Random Access Product Maker");
        setLayout(new GridLayout(6, 2, 5, 5));
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        add(new JLabel("Name:")); nameField = new JTextField(); add(nameField);
        add(new JLabel("Description:")); descField = new JTextField(); add(descField);
        add(new JLabel("ID:")); idField = new JTextField(); add(idField);
        add(new JLabel("Cost:")); costField = new JTextField(); add(costField);
        add(new JLabel("Record Count:")); countField = new JTextField("0"); countField.setEditable(false); add(countField);

        JButton addBtn = new JButton("Add");
        JButton quitBtn = new JButton("Quit");
        add(addBtn); add(quitBtn);

        try {
            raf = new RandomAccessFile("products.dat", "rw");
            recordCount = (int)(raf.length() / Product.RECORD_SIZE);
            countField.setText(String.valueOf(recordCount));
        } catch (IOException e) { e.printStackTrace(); }

        addBtn.addActionListener(e -> addProduct());
        quitBtn.addActionListener(e -> {
            try { raf.close(); } catch (IOException ex) { ex.printStackTrace(); }
            System.exit(0);
        });

        pack(); setVisible(true);
    }

    private void addProduct() {
        String name = nameField.getText().trim();
        String desc = descField.getText().trim();
        String id = idField.getText().trim();
        String costStr = costField.getText().trim();

        if (name.isEmpty() || desc.isEmpty() || id.isEmpty() || costStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields.");
            return;
        }

        try {
            double cost = Double.parseDouble(costStr);
            Product p = new Product(name, desc, id, cost);
            raf.seek(raf.length()); // go to end
            raf.writeChars(p.getPaddedName());
            raf.writeChars(p.getPaddedDescription());
            raf.writeChars(p.getPaddedID());
            raf.writeDouble(cost);

            recordCount++;
            countField.setText(String.valueOf(recordCount));
            nameField.setText(""); descField.setText(""); idField.setText(""); costField.setText("");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Cost must be a number.");
        } catch (IOException ex) { ex.printStackTrace(); }
    }

    public static void main(String[] args) { new RandProductMaker(); }
}