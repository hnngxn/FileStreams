import javax.swing.*;
import java.awt.*;
import java.io.*;

public class RandProductSearch extends JFrame {
    private JTextField searchField;
    private JTextArea resultArea;

    public RandProductSearch() {
        setTitle("Product Search");
        setLayout(new BorderLayout(5, 5));
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel top = new JPanel(new FlowLayout());
        top.add(new JLabel("Search Name:"));
        searchField = new JTextField(20); top.add(searchField);
        JButton searchBtn = new JButton("Search"); top.add(searchBtn);
        JButton quitBtn = new JButton("Quit"); top.add(quitBtn);

        resultArea = new JTextArea(10, 40);
        resultArea.setEditable(false);

        add(top, BorderLayout.NORTH);
        add(new JScrollPane(resultArea), BorderLayout.CENTER);

        searchBtn.addActionListener(e -> search());
        quitBtn.addActionListener(e -> System.exit(0));

        pack(); setVisible(true);
    }

    private void search() {
        String term = searchField.getText().trim().toLowerCase();
        resultArea.setText("");

        try (RandomAccessFile raf = new RandomAccessFile("products.dat", "r")) {
            long numRecords = raf.length() / Product.RECORD_SIZE;
            for (int i = 0; i < numRecords; i++) {
                raf.seek((long) i * Product.RECORD_SIZE);
                char[] nameChars = new char[Product.NAME_LEN];
                for (int j = 0; j < Product.NAME_LEN; j++) nameChars[j] = raf.readChar();
                char[] descChars = new char[Product.DESC_LEN];
                for (int j = 0; j < Product.DESC_LEN; j++) descChars[j] = raf.readChar();
                char[] idChars = new char[Product.ID_LEN];
                for (int j = 0; j < Product.ID_LEN; j++) idChars[j] = raf.readChar();
                double cost = raf.readDouble();

                String name = new String(nameChars).trim();
                if (name.toLowerCase().contains(term)) {
                    resultArea.append("Name: " + name + "\n");
                    resultArea.append("Desc: " + new String(descChars).trim() + "\n");
                    resultArea.append("ID:   " + new String(idChars).trim() + "\n");
                    resultArea.append("Cost: $" + cost + "\n\n");
                }
            }
            if (resultArea.getText().isEmpty()) resultArea.setText("No matches found.");
        } catch (IOException ex) { ex.printStackTrace(); }
    }

    public static void main(String[] args) { new RandProductSearch(); }
}