/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package os_simulator;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;


/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

public class PageReplacement extends JFrame implements ActionListener {
    private static final int MAX_FRAMES = 20;
    private static final int MAX_PAGES = 100;
    private static final int MAX_PAGE_NUMBER = 999;
private static final Color BACKGROUND = new Color(250, 247, 255);
private static final Color NAVY = new Color(80, 55, 120);
private static final Color ACCENT = new Color(150, 110, 200);
private static final Color LIGHT_BLUE = new Color(235, 220, 250);
private static final Color LIGHT_GREEN = new Color(255, 225, 238);
private static final Color BORDER = new Color(215, 195, 230);

    private final JTextField frameInput = new JTextField("3", 5);
    private final JTextField pageInput = new JTextField("7,0,1,2,0,3,0,4", 30);
    private final JButton runButton = new JButton("Run All Algorithms");
    private final JButton clearButton = new JButton("Clear Results");
    private final JPanel resultsPanel = new JPanel();
    private final JScrollPane mainScroll;

    public PageReplacement() {
        setTitle("Page Replacement Simulator - FIFO, Optimal, LRU");
        setSize(1120, 820);
        setMinimumSize(new Dimension(780, 570));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(BACKGROUND);
        setLayout(new BorderLayout(0, 0));

        JPanel header = new JPanel(new BorderLayout(0, 12));
        header.setBackground(Color.WHITE);
        header.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER),
                BorderFactory.createEmptyBorder(20, 24, 18, 24)));

        JLabel title = new JLabel("Page Replacement Simulator");
        title.setFont(new Font("SansSerif", Font.BOLD, 25));
        title.setForeground(NAVY);
        JLabel subtitle = new JLabel("Compare FIFO, Optimal, and LRU using the same page reference string.");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitle.setForeground(new Color(94, 102, 119));
        JPanel titleBox = new JPanel();
        titleBox.setOpaque(false);
        titleBox.setLayout(new BoxLayout(titleBox, BoxLayout.Y_AXIS));
        titleBox.add(title);
        titleBox.add(Box.createVerticalStrut(4));
        titleBox.add(subtitle);
        header.add(titleBox, BorderLayout.NORTH);

        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 6));
        controls.setOpaque(false);
        controls.add(new JLabel("Number of frames:"));
        controls.add(frameInput);
        controls.add(new JLabel("Page reference string:"));
        controls.add(pageInput);
        styleButton(runButton, ACCENT, Color.WHITE);
        styleButton(clearButton, new Color(234, 237, 245), NAVY);
        controls.add(runButton);
        controls.add(clearButton);
        header.add(controls, BorderLayout.CENTER);
        add(header, BorderLayout.NORTH);

        frameInput.addActionListener(this);
        pageInput.addActionListener(this);
        runButton.addActionListener(this);
        clearButton.addActionListener(e -> {
            resultsPanel.removeAll();
            addStartMessage();
            resultsPanel.revalidate();
            resultsPanel.repaint();
        });

        resultsPanel.setLayout(new BoxLayout(resultsPanel, BoxLayout.Y_AXIS));
        resultsPanel.setBackground(BACKGROUND);
        resultsPanel.setBorder(BorderFactory.createEmptyBorder(18, 22, 28, 22));
        addStartMessage();

        mainScroll = new JScrollPane(resultsPanel,
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        mainScroll.setBorder(BorderFactory.createEmptyBorder());
        mainScroll.getVerticalScrollBar().setUnitIncrement(22);
        add(mainScroll, BorderLayout.CENTER);
    }

    private static void styleButton(JButton button, Color bg, Color fg) {
        button.setFont(new Font("SansSerif", Font.BOLD, 13));
        button.setBackground(bg);
        button.setForeground(fg);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(bg),
                BorderFactory.createEmptyBorder(9, 12, 9, 12)));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    private static JPanel card() {
        JPanel p = new JPanel(new BorderLayout(0, 12));
        p.setBackground(Color.WHITE);
        p.setAlignmentX(Component.LEFT_ALIGNMENT);
        p.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER),
                BorderFactory.createEmptyBorder(16, 16, 16, 16)));
        return p;
    }

    private void addStartMessage() {
        JPanel start = card();
        JLabel label = new JLabel("Enter a number of frames and a page reference string, then click Run All Algorithms.");
        label.setForeground(NAVY);
        start.add(label);
        resultsPanel.add(start);
    }

    private void inputError(JTextField field, String message) {
        JOptionPane.showMessageDialog(this, message,
                "Invalid Input", JOptionPane.ERROR_MESSAGE);
        field.requestFocusInWindow();
        field.selectAll();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String frameText = frameInput.getText().trim();
        String pageText = pageInput.getText().trim();

        int framesNum;
        if (!frameText.matches("[0-9]+") || frameText.length() > 9) {
            inputError(frameInput, "Enter a whole number of frames from 1 to " + MAX_FRAMES + ".");
            return;
        }
        framesNum = Integer.parseInt(frameText);
        if (framesNum < 1 || framesNum > MAX_FRAMES) {
            inputError(frameInput, "Enter a whole number of frames from 1 to " + MAX_FRAMES + ".");
            return;
        }
        if (!pageText.matches("[0-9]+(\\s*,\\s*[0-9]+|\\s+[0-9]+)*")) {
            inputError(pageInput, "Enter page numbers separated by commas or spaces, such as 7,0,1,2,0,3.");
            return;
        }
        String[] tokens = pageText.split("\\s*,\\s*|\\s+");
        if (tokens.length == 0 || tokens.length > MAX_PAGES) {
            inputError(pageInput, "Enter between 1 and " + MAX_PAGES + " page numbers.");
            return;
        }
        int[] pages = new int[tokens.length];
        for (int i = 0; i < tokens.length; i++) {
            if (tokens[i].length() > 9) {
                inputError(pageInput, "Page numbers must be from 0 to " + MAX_PAGE_NUMBER + ".");
                return;
            }
            pages[i] = Integer.parseInt(tokens[i]);
            if (pages[i] > MAX_PAGE_NUMBER) {
                inputError(pageInput, "Page numbers must be from 0 to " + MAX_PAGE_NUMBER + ".");
                return;
            }
        }
        showResults(framesNum, pages);
    }

    private void showResults(int framesNum, int[] pages) {
        resultsPanel.removeAll();

        DefaultTableModel summary = readOnlyModel(new String[]{
                "Algorithm", "Page Faults", "Hits", "Hit Ratio", "Miss Ratio"});

        String[] names = {"FIFO", "Optimal", "LRU"};
        DefaultTableModel[] stepsModels = new DefaultTableModel[names.length];
        int[] faults = new int[names.length];

        for (int k = 0; k < names.length; k++) {
            DefaultTableModel steps = stepsTable(framesNum);
            if (k == 0) faults[k] = fifo(framesNum, pages, steps);
            else if (k == 1) faults[k] = optimal(framesNum, pages, steps);
            else faults[k] = lru(framesNum, pages, steps);
            stepsModels[k] = steps;
            int hits = pages.length - faults[k];
            summary.addRow(new Object[]{
                    names[k], faults[k], hits,
                    String.format("%.2f%%", 100.0 * hits / pages.length),
                    String.format("%.2f%%", 100.0 * faults[k] / pages.length)
            });
        }

        JPanel overviewCard = card();
        JLabel overviewTitle = sectionTitle("Comparison Summary");
        overviewCard.add(overviewTitle, BorderLayout.NORTH);
        JTable overviewTable = styledTable(summary);
        overviewCard.add(tableScroll(overviewTable, 115), BorderLayout.CENTER);
        resultsPanel.add(overviewCard);
        resultsPanel.add(Box.createVerticalStrut(16));

        for (int k = 0; k < names.length; k++) {
            JPanel algoCard = card();
            JPanel heading = new JPanel(new BorderLayout());
            heading.setOpaque(false);
            heading.add(sectionTitle((k + 1) + ". " + names[k] + " Page Replacement"), BorderLayout.WEST);
            JLabel count = new JLabel(faults[k] + " faults  |  " + (pages.length - faults[k]) + " hits");
            count.setFont(new Font("SansSerif", Font.BOLD, 13));
            count.setForeground(ACCENT);
            heading.add(count, BorderLayout.EAST);
            algoCard.add(heading, BorderLayout.NORTH);

            JPanel content = new JPanel();
            content.setOpaque(false);
            content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));

         
            JLabel diagramTitle =   new JLabel("Frame Diagram (pink = hit, purple = fault)");
            diagramTitle.setForeground(NAVY);
            diagramTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
            content.add(diagramTitle);
            content.add(Box.createVerticalStrut(7));

            JScrollPane graphScroll = new JScrollPane(
                    new FramesDiagram(stepsModels[k], framesNum),
                    JScrollPane.VERTICAL_SCROLLBAR_NEVER,
                    JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
            graphScroll.getHorizontalScrollBar().setUnitIncrement(30);
            graphScroll.setPreferredSize(new Dimension(900, Math.max(155, 95 + 34 * framesNum)));
            graphScroll.setMaximumSize(new Dimension(Integer.MAX_VALUE, Math.max(155, 95 + 34 * framesNum)));
            graphScroll.setAlignmentX(Component.LEFT_ALIGNMENT);
            graphScroll.setBorder(BorderFactory.createLineBorder(BORDER));
            content.add(graphScroll);
            content.add(Box.createVerticalStrut(14));

            JLabel stepsTitle = new JLabel("Step-by-Step Results");
            stepsTitle.setForeground(NAVY);
            stepsTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
            content.add(stepsTitle);
            content.add(Box.createVerticalStrut(7));

            JTable stepTable = styledTable(stepsModels[k]);
            JScrollPane stepScroll = tableScroll(stepTable,
                    Math.min(280, 24 * (stepsModels[k].getRowCount() + 1) + 6));
            stepScroll.setAlignmentX(Component.LEFT_ALIGNMENT);
            stepScroll.setMaximumSize(new Dimension(Integer.MAX_VALUE,
                    Math.min(280, 24 * (stepsModels[k].getRowCount() + 1) + 6)));
            content.add(stepScroll);

            algoCard.add(content, BorderLayout.CENTER);
            resultsPanel.add(algoCard);
            resultsPanel.add(Box.createVerticalStrut(16));
        }
        resultsPanel.revalidate();
        resultsPanel.repaint();
        SwingUtilities.invokeLater(() -> mainScroll.getVerticalScrollBar().setValue(0));
    }

    private static JLabel sectionTitle(String name) {
        JLabel l = new JLabel(name);
        l.setFont(new Font("SansSerif", Font.BOLD, 18));
        l.setForeground(NAVY);
        return l;
    }

    private static JTable styledTable(DefaultTableModel model) {
        JTable table = new JTable(model);
        table.setRowHeight(25);
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));
        table.getTableHeader().setBackground(LIGHT_BLUE);
        table.getTableHeader().setForeground(NAVY);
        table.setFillsViewportHeight(true);
        table.setSelectionBackground(LIGHT_BLUE);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        DefaultTableCellRenderer centered = new DefaultTableCellRenderer();
        centered.setHorizontalAlignment(SwingConstants.CENTER);
        for (int c = 0; c < table.getColumnCount(); c++) {
            table.getColumnModel().getColumn(c).setCellRenderer(centered);
            table.getColumnModel().getColumn(c).setPreferredWidth(c == 0 ? 115 : 105);
        }
        return table;
    }

    private static JScrollPane tableScroll(JTable table, int height) {
        JScrollPane scroll = new JScrollPane(table,
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scroll.setPreferredSize(new Dimension(900, height));
        scroll.setBorder(BorderFactory.createLineBorder(BORDER));
        return scroll;
    }

    private static DefaultTableModel readOnlyModel(String[] columns) {
        return new DefaultTableModel(columns, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };
    }

    private static DefaultTableModel stepsTable(int framesNum) {
        String[] columns = new String[framesNum + 3];
        columns[0] = "Step";
        columns[1] = "Page";
        for (int i = 0; i < framesNum; i++) columns[i + 2] = "Frame " + (i + 1);
        columns[framesNum + 2] = "Result";
        return readOnlyModel(columns);
    }

    private static void showStep(DefaultTableModel model, int index, int page, int[] frames, boolean fault) {
        Object[] row = new Object[frames.length + 3];
        row[0] = index + 1;
        row[1] = page;
        for (int j = 0; j < frames.length; j++) row[j + 2] = frames[j] == -1 ? "-" : frames[j];
        row[frames.length + 2] = fault ? "Page Fault" : "Page Hit";
        model.addRow(row);
    }

    private static int findPage(int[] frames, int page) {
        for (int i = 0; i < frames.length; i++) if (frames[i] == page) return i;
        return -1;
    }

    private static int[] emptyFrames(int framesNum) {
        int[] frames = new int[framesNum];
        java.util.Arrays.fill(frames, -1);
        return frames;
    }

    private static int fifo(int framesNum, int[] pages, DefaultTableModel model) {
        int[] frames = emptyFrames(framesNum);
        int next = 0, faults = 0;
        for (int i = 0; i < pages.length; i++) {
            boolean fault = findPage(frames, pages[i]) == -1;
            if (fault) {
                frames[next] = pages[i];
                next = (next + 1) % framesNum;
                faults++;
            }
            showStep(model, i, pages[i], frames, fault);
        }
        return faults;
    }

    private static int optimal(int framesNum, int[] pages, DefaultTableModel model) {
        int[] frames = emptyFrames(framesNum);
        int faults = 0;
        for (int i = 0; i < pages.length; i++) {
            boolean fault = findPage(frames, pages[i]) == -1;
            if (fault) {
                int position = findPage(frames, -1);
                if (position == -1) {
                    int farthest = -1;
                    for (int index = 0; index < framesNum; index++) {
                        int nextUse = i + 1;
                        while (nextUse < pages.length && pages[nextUse] != frames[index]) nextUse++;
                        if (nextUse > farthest) {
                            farthest = nextUse;
                            position = index;
                        }
                    }
                }
                frames[position] = pages[i];
                faults++;
            }
            showStep(model, i, pages[i], frames, fault);
        }
        return faults;
    }

    private static int lru(int framesNum, int[] pages, DefaultTableModel model) {
        int[] frames = emptyFrames(framesNum);
        int[] lastUsed = new int[framesNum];
        int faults = 0;
        for (int i = 0; i < pages.length; i++) {
            int position = findPage(frames, pages[i]);
            boolean fault = position == -1;
            if (fault) {
                position = findPage(frames, -1);
                if (position == -1) {
                    position = 0;
                    for (int j = 1; j < framesNum; j++) {
                        if (lastUsed[j] < lastUsed[position]) position = j;
                    }
                }
                frames[position] = pages[i];
                faults++;
            }
            lastUsed[position] = i;
            showStep(model, i, pages[i], frames, fault);
        }
        return faults;
    }

    private static class FramesDiagram extends JPanel {
        private static final int LEFT = 72, TOP = 64, CELL_W = 48, CELL_H = 34;
        private final DefaultTableModel steps;
        private final int frameCount;

        FramesDiagram(DefaultTableModel steps, int frameCount) {
            this.steps = steps;
            this.frameCount = frameCount;
            setBackground(Color.WHITE);
            setPreferredSize(new Dimension(LEFT + steps.getRowCount() * CELL_W + 24,
                    TOP + frameCount * CELL_H + 42));
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            g2.setFont(new Font("SansSerif", Font.PLAIN, 12));
            FontMetrics fm = g2.getFontMetrics();

            g2.setColor(NAVY);
            g2.drawString("Page", 16, TOP - 28);
            for (int frame = 0; frame < frameCount; frame++) {
                g2.drawString("F" + (frame + 1), 18, TOP + frame * CELL_H + 22);
            }
            for (int i = 0; i < steps.getRowCount(); i++) {
                int x = LEFT + i * CELL_W;
                String page = String.valueOf(steps.getValueAt(i, 1));
                boolean fault = "Page Fault".equals(steps.getValueAt(i, frameCount + 2));
                Color cellColor = fault ? LIGHT_BLUE : LIGHT_GREEN;
                g2.setColor(NAVY);
                g2.drawString(page, x + (CELL_W - fm.stringWidth(page)) / 2, TOP - 28);
                for (int frame = 0; frame < frameCount; frame++) {
                    int y = TOP + frame * CELL_H;
                    g2.setColor(cellColor);
                    g2.fillRoundRect(x + 2, y + 1, CELL_W - 4, CELL_H - 3, 5, 5);
                    g2.setColor(BORDER);
                    g2.drawRoundRect(x + 2, y + 1, CELL_W - 4, CELL_H - 3, 5, 5);
                    String value = String.valueOf(steps.getValueAt(i, frame + 2));
                    if ("-".equals(value)) value = "";
                    g2.setColor(NAVY);
                    g2.drawString(value, x + (CELL_W - fm.stringWidth(value)) / 2,
                            y + (CELL_H + fm.getAscent() - fm.getDescent()) / 2);
                }
                g2.setColor(fault ? ACCENT : new Color(43, 139, 88));
                String status = fault ? "F" : "H";
                g2.drawString(status, x + (CELL_W - fm.stringWidth(status)) / 2,
                        TOP + frameCount * CELL_H + 19);
            }
            g2.dispose();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PageReplacement().setVisible(true));
    }
}


