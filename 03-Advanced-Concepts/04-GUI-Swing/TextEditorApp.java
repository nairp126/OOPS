// TextEditorApp.java — 03-Advanced-Concepts/04-GUI-Swing
// Concept: JTextArea, JScrollPane, JMenuBar, and ActionListeners
// Module: 03-Advanced-Concepts
//
// A minimal text editor demonstrating:
//   • JTextArea for multi-line text input
//   • JScrollPane to add scrollbars automatically
//   • JMenuBar + JMenu + JMenuItem for a File menu
//   • ActionListener to handle menu item clicks

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TextEditorApp extends JFrame {

    private JTextArea textArea;   // the main editing area
    private JLabel statusBar;     // shows character count at the bottom

    public TextEditorApp() {
        setTitle("Simple Text Editor");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // --- Text area with scroll support ---
        textArea = new JTextArea();
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 14));  // monospace for code
        textArea.setLineWrap(true);       // wrap long lines
        textArea.setWrapStyleWord(true);  // wrap at word boundaries, not mid-word

        // JScrollPane adds scrollbars when content overflows
        JScrollPane scrollPane = new JScrollPane(textArea);
        add(scrollPane, BorderLayout.CENTER);  // CENTER expands to fill available space

        // --- Status bar at the bottom ---
        statusBar = new JLabel("Characters: 0");
        statusBar.setBorder(BorderFactory.createEmptyBorder(2, 5, 2, 5));
        add(statusBar, BorderLayout.SOUTH);

        // Update character count whenever text changes
        textArea.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e)  { updateStatus(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e)  { updateStatus(); }
            public void changedUpdate(javax.swing.event.DocumentEvent e) { updateStatus(); }
        });

        // --- Menu bar ---
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");

        // "Clear" menu item — clears the text area
        JMenuItem clearItem = new JMenuItem("Clear");
        clearItem.addActionListener(e -> textArea.setText(""));

        // "Word Count" menu item — counts words in the text area
        JMenuItem wordCountItem = new JMenuItem("Word Count");
        wordCountItem.addActionListener(e -> {
            String text = textArea.getText().trim();
            int words = text.isEmpty() ? 0 : text.split("\\s+").length;
            JOptionPane.showMessageDialog(this, "Word count: " + words);
        });

        // "Exit" menu item
        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> System.exit(0));

        fileMenu.add(clearItem);
        fileMenu.add(wordCountItem);
        fileMenu.addSeparator();  // horizontal divider line
        fileMenu.add(exitItem);
        menuBar.add(fileMenu);
        setJMenuBar(menuBar);

        setLocationRelativeTo(null);  // center on screen
        setVisible(true);
    }

    private void updateStatus() {
        statusBar.setText("Characters: " + textArea.getText().length());
    }

    public static void main(String[] args) {
        // All Swing operations must run on the Event Dispatch Thread (EDT)
        SwingUtilities.invokeLater(TextEditorApp::new);
    }
}
