package Game;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CoreSciFiTerminalGUI extends JFrame {

    // Terminal Style Colors
    private static final Color ATMOSPHERE_BG = new Color(5, 8, 6);
    private static final Color TERMINAL_GLOW = new Color(30, 255, 150);
    private static final Color MATRIX_DIM = new Color(15, 100, 60);
    
    // Core Monospace Font
    private static final Font TERMINAL_FONT = new Font("Courier New", Font.BOLD, 15);

    private JTextArea displayViewport;
    private JTextField commandInput;
    
    public void print(String s){
    	displayViewport.append(s+"\n");
    }

    public CoreSciFiTerminalGUI() {
        // Window Initialization
        setTitle("NO RETRUN");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(ATMOSPHERE_BG);
        setLayout(new BorderLayout(0, 15));
        
        // Window Padding
        ((JPanel)getContentPane()).setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // 1. Text Viewport (Blank Output Screen)
        displayViewport = new JTextArea();
        displayViewport.setBackground(ATMOSPHERE_BG);
        displayViewport.setForeground(TERMINAL_GLOW);
        displayViewport.setFont(TERMINAL_FONT);
        displayViewport.setEditable(false);
        displayViewport.setLineWrap(true);
        displayViewport.setWrapStyleWord(true);
        displayViewport.setCaretColor(TERMINAL_GLOW);

        JScrollPane scrollPane = new JScrollPane(displayViewport);
        scrollPane.setBorder(BorderFactory.createLineBorder(MATRIX_DIM, 1));
        scrollPane.getVerticalScrollBar().setBackground(ATMOSPHERE_BG);
        add(scrollPane, BorderLayout.CENTER);

        // 2. Command Prompt Area (Input Line)
        JPanel inputPanel = new JPanel(new BorderLayout(10, 0));
        inputPanel.setBackground(ATMOSPHERE_BG);

        JLabel promptIndicator = new JLabel("COMMANDS ");
        promptIndicator.setFont(TERMINAL_FONT);
        promptIndicator.setForeground(TERMINAL_GLOW);
        inputPanel.add(promptIndicator, BorderLayout.WEST);

        commandInput = new JTextField();
        commandInput.setBackground(ATMOSPHERE_BG);
        commandInput.setForeground(TERMINAL_GLOW);
        commandInput.setCaretColor(TERMINAL_GLOW);
        commandInput.setFont(TERMINAL_FONT);
        commandInput.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, MATRIX_DIM));
        
        // Basic echo handler to test text delivery to the screen
        commandInput.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String entry = commandInput.getText().trim();
                if (!entry.isEmpty()) {
                   Game.runGameGUI(entry);
                    commandInput.setText("");
                }
            }
        });
        
        inputPanel.add(commandInput, BorderLayout.CENTER);
        add(inputPanel, BorderLayout.SOUTH);
    }

    public static void main(String[] args) {
        // Enforce look-and-feel consistency across different platforms
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> {
            new CoreSciFiTerminalGUI().setVisible(true);
        });
    }
}

