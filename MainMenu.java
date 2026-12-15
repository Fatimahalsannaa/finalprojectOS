/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package os_simulator;

/**
 *
 * @author alifa
 */

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class MainMenu extends JFrame {

    private static final Color BACKGROUND = new Color(255, 246, 250);
    private static final Color CARD = Color.WHITE;
    private static final Color TITLE = new Color(139, 55, 95);
    private static final Color BUTTON = new Color(236, 133, 174);
    private static final Color BUTTON_HOVER = new Color(216, 101, 150);
    private static final Color BORDER = new Color(246, 205, 223);

    public MainMenu() {
        setTitle("Operating Systems Simulator - Main Menu");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(650, 560);
        setMinimumSize(new Dimension(510, 500));
        setLocationRelativeTo(null);

        JPanel background = new JPanel(new GridBagLayout());
        background.setBackground(BACKGROUND);
        background.setBorder(new EmptyBorder(24, 30, 24, 30));
        setContentPane(background);

        JPanel card = new JPanel(new BorderLayout(0, 20));
        card.setBackground(CARD);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER, 1),
                new EmptyBorder(32, 42, 32, 42)));
        GridBagConstraints outer = new GridBagConstraints();
        outer.fill = GridBagConstraints.BOTH;
        outer.weightx = 1;
        outer.weighty = 1;
        background.add(card, outer);

        JPanel heading = new JPanel();
        heading.setOpaque(false);
        heading.setLayout(new BoxLayout(heading, BoxLayout.Y_AXIS));

        JLabel titleLabel = new JLabel("Operating Systems Simulator");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 25));
        titleLabel.setForeground(TITLE);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitleLabel = new JLabel("Choose a module to begin");
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 15));
        subtitleLabel.setForeground(new Color(135, 105, 120));
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        heading.add(titleLabel);
        heading.add(Box.createVerticalStrut(10));
        heading.add(subtitleLabel);
        card.add(heading, BorderLayout.NORTH);

        JPanel buttons = new JPanel(new GridLayout(4, 1, 0, 14));
        buttons.setOpaque(false);

        JButton cpuButton = makeButton("CPU Scheduling");
        JButton memoryButton = makeButton("Memory Allocation");
        JButton pageButton = makeButton("Page Replacement");
        JButton exitButton = makeButton("Exit");

        cpuButton.addActionListener(e -> new CPUSchedulingFCFSSJF().setVisible(true));
        memoryButton.addActionListener(e -> new MemoryAllocationGUI().setVisible(true));
        pageButton.addActionListener(e -> new PageReplacement().setVisible(true));
        exitButton.addActionListener(e -> System.exit(0));

        buttons.add(cpuButton);
        buttons.add(memoryButton);
        buttons.add(pageButton);
        buttons.add(exitButton);
        card.add(buttons, BorderLayout.CENTER);

        JLabel footer = new JLabel("CPU Scheduling  |  Memory Allocation  |  Page Replacement", SwingConstants.CENTER);
        footer.setForeground(new Color(150, 125, 140));
        footer.setFont(new Font("Arial", Font.PLAIN, 12));
        card.add(footer, BorderLayout.SOUTH);
    }

    private JButton makeButton(String label) {
        JButton button = new JButton(label);
        button.setFont(new Font("Arial", Font.BOLD, 17));
        button.setForeground(Color.WHITE);
        button.setBackground(BUTTON);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                button.setBackground(BUTTON_HOVER);
            }
            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                button.setBackground(BUTTON);
            }
        });
        return button;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainMenu().setVisible(true));
    }
}

      