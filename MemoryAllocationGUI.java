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
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Arrays;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */


    
public class MemoryAllocationGUI extends JFrame {
      
private static final Color BACKGROUND = new Color(245, 249, 255);
private static final Color NAVY = new Color(35, 65, 110);
private static final Color ACCENT = new Color(85, 150, 220);
private static final Color LIGHT_PINK = new Color(220, 235, 255);
private static final Color BORDER = new Color(190, 215, 245);
    private static final Pattern SIZE_PATTERN =
            Pattern.compile("^([0-9]*\\.?[0-9]+)\\s*([a-zA-Z]*)$");

    private final boolean smartUnits = true;
    private final JTextField blockCountField = new JTextField("5", 7);
    private final JTextField blockSizesField = new JTextField("200, 700, 400, 300, 600", 32);
    private final JTextField processCountField = new JTextField("4", 7);
    private final JTextField processSizesField = new JTextField("313, 550, 120, 426", 32);
    private final JButton runButton = new JButton("Run All Algorithms");
    private final JButton clearButton = new JButton("Clear Results");

    private static final String[] COLUMNS = {
        "Process", "Process Size", "Allocated Block", "Remaining Memory", "Status"
    };
    private final DefaultTableModel[] resultModels = new DefaultTableModel[3];
    private final JTable[] resultTables = new JTable[3];
    private final JLabel[] resultSummaries = new JLabel[3];
    private final JPanel[] cards = new JPanel[3];
    private final JLabel statusLabel = new JLabel("Enter the inputs and click Run All Algorithms.");

    public MemoryAllocationGUI() {
        setTitle("Contiguous Memory Allocation Simulator");
        setSize(1100, 800);
        setMinimumSize(new Dimension(800, 550));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(BACKGROUND);

        JPanel header = new JPanel(new BorderLayout(0, 14));
        header.setBackground(Color.WHITE);
        header.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER),
                BorderFactory.createEmptyBorder(20, 26, 20, 26)));

        JPanel headings = new JPanel();
        headings.setOpaque(false);
        headings.setLayout(new BoxLayout(headings, BoxLayout.Y_AXIS));
        JLabel title = new JLabel("Contiguous Memory Allocation Simulator");
        title.setFont(new Font("SansSerif", Font.BOLD, 24));
        title.setForeground(NAVY);
        JLabel subtitle = new JLabel("Compare First Fit, Best Fit, and Worst Fit with the same inputs.");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitle.setForeground(new Color(134, 94, 112));
        headings.add(title);
        headings.add(Box.createVerticalStrut(5));
        headings.add(subtitle);
        header.add(headings, BorderLayout.NORTH);

        JPanel fields = new JPanel(new GridBagLayout());
        fields.setOpaque(false);
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(5, 5, 5, 13);
        c.anchor = GridBagConstraints.WEST;
        c.fill = GridBagConstraints.HORIZONTAL;
        addField(fields, c, 0, "Number of Blocks:", blockCountField, "Block Sizes:", blockSizesField);
        addField(fields, c, 1, "Number of Processes:", processCountField, "Process Sizes:", processSizesField);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        buttons.setOpaque(false);
        styleButton(runButton, ACCENT, Color.WHITE);
        styleButton(clearButton, LIGHT_PINK, NAVY);
        buttons.add(runButton);
        buttons.add(clearButton);
        c.gridy = 2;
        c.gridx = 0;
        c.gridwidth = 4;
        c.weightx = 0;
        fields.add(buttons, c);
        header.add(fields, BorderLayout.CENTER);

        JLabel unitsHint = new JLabel("Use Bytes, KB, MB, or GB (for example: 512 KB, 2 MB). No unit means Bytes.");
        unitsHint.setFont(new Font("SansSerif", Font.PLAIN, 12));
        unitsHint.setForeground(new Color(134, 94, 112));
        header.add(unitsHint, BorderLayout.SOUTH);
        add(header, BorderLayout.NORTH);

        JPanel resultsStack = new JPanel();
        resultsStack.setBackground(BACKGROUND);
        resultsStack.setLayout(new BoxLayout(resultsStack, BoxLayout.Y_AXIS));
        resultsStack.setBorder(BorderFactory.createEmptyBorder(18, 24, 18, 24));
        String[] names = {"First Fit", "Best Fit", "Worst Fit"};
        for (int i = 0; i < names.length; i++) {
            cards[i] = createResultCard(names[i], i);
            resultsStack.add(cards[i]);
            resultsStack.add(Box.createVerticalStrut(16));
        }
        JScrollPane resultsScroll = new JScrollPane(resultsStack,
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        resultsScroll.setBorder(null);
        resultsScroll.getVerticalScrollBar().setUnitIncrement(20);
        add(resultsScroll, BorderLayout.CENTER);

        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(Color.WHITE);
        footer.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, BORDER),
                BorderFactory.createEmptyBorder(11, 26, 11, 26)));
        statusLabel.setForeground(NAVY);
        statusLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        footer.add(statusLabel, BorderLayout.CENTER);
        add(footer, BorderLayout.SOUTH);

        runButton.addActionListener(e -> runSimulation());
        clearButton.addActionListener(e -> clearResults());
        getRootPane().setDefaultButton(runButton);
    }

    private JPanel createResultCard(String name, int index) {
        JPanel panel = new JPanel(new BorderLayout(0, 10));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER),
                BorderFactory.createEmptyBorder(14, 16, 14, 16)));
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 320));
        panel.setPreferredSize(new Dimension(950, 255));

        JLabel heading = new JLabel(name);
        heading.setForeground(NAVY);
        heading.setFont(new Font("SansSerif", Font.BOLD, 19));
        panel.add(heading, BorderLayout.NORTH);

        resultModels[index] = new DefaultTableModel(COLUMNS, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };
        JTable table = new JTable(resultModels[index]);
        resultTables[index] = table;
        table.setFont(new Font("SansSerif", Font.PLAIN, 13));
        table.setRowHeight(27);
        table.setSelectionBackground(LIGHT_PINK);
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 13));
        table.getTableHeader().setBackground(LIGHT_PINK);
        table.getTableHeader().setForeground(NAVY);
        table.setAutoCreateRowSorter(false);
        table.setFillsViewportHeight(true);
        JScrollPane tableScroll = new JScrollPane(table);
        tableScroll.setPreferredSize(new Dimension(850, 145));
        panel.add(tableScroll, BorderLayout.CENTER);

        resultSummaries[index] = new JLabel("No results yet.");
        resultSummaries[index].setForeground(NAVY);
        resultSummaries[index].setFont(new Font("SansSerif", Font.PLAIN, 13));
        panel.add(resultSummaries[index], BorderLayout.SOUTH);
        return panel;
    }

    private void clearResults() {
        for (int i = 0; i < resultModels.length; i++) {
            resultModels[i].setRowCount(0);
            resultSummaries[i].setText("No results yet.");
        }
        statusLabel.setText("Results cleared. Enter the inputs and click Run All Algorithms.");
    }

    private static JLabel formLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("SansSerif", Font.BOLD, 13));
        label.setForeground(NAVY);
        return label;
    }

    private static void addField(JPanel panel, GridBagConstraints c, int row,
                                 String leftLabel, JTextField count,
                                 String rightLabel, JTextField sizes) {
        c.gridy = row;
        c.gridx = 0;
        c.weightx = 0;
        panel.add(formLabel(leftLabel), c);
        c.gridx = 1;
        count.setFont(new Font("SansSerif", Font.PLAIN, 14));
        panel.add(count, c);
        c.gridx = 2;
        panel.add(formLabel(rightLabel), c);
        c.gridx = 3;
        c.weightx = 1;
        sizes.setFont(new Font("SansSerif", Font.PLAIN, 14));
        panel.add(sizes, c);
    }

    private static void styleButton(JButton button, Color bg, Color fg) {
        button.setFont(new Font("SansSerif", Font.BOLD, 13));
        button.setBackground(bg);
        button.setForeground(fg);
        button.setOpaque(true);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(bg.darker()),
                BorderFactory.createEmptyBorder(9, 16, 9, 16)));
    }

    private static double toBytes(double value, String unit) {
        switch (unit.trim().toUpperCase(Locale.ROOT)) {
            case "B":
            case "BYTE":
            case "BYTES": return value;
            case "KB": return value * 1024.0;
            case "MB": return value * 1024.0 * 1024.0;
            case "GB": return value * 1024.0 * 1024.0 * 1024.0;
            default: throw new NumberFormatException("Unknown memory unit: " + unit);
        }
    }

    private static double[] parseSizes(String input, String defaultUnit) {
        if (input == null || input.trim().isEmpty()) throw new NumberFormatException();
        String[] parts = input.trim().split("\\s*,\\s*", -1);
        double[] sizes = new double[parts.length];
        for (int i = 0; i < parts.length; i++) {
            Matcher matcher = SIZE_PATTERN.matcher(parts[i].trim());
            if (!matcher.matches()) throw new NumberFormatException();
            double number = Double.parseDouble(matcher.group(1));
            if (!Double.isFinite(number) || number <= 0) throw new NumberFormatException();
            String unit = matcher.group(2).isEmpty() ? defaultUnit : matcher.group(2);
            sizes[i] = toBytes(number, unit);
            if (!Double.isFinite(sizes[i]) || sizes[i] <= 0) throw new NumberFormatException();
        }
        return sizes;
    }

    private String formatSize(double bytes) {
        DecimalFormat format = new DecimalFormat("0.##", DecimalFormatSymbols.getInstance(Locale.US));
        if (!smartUnits) return format.format(bytes) + " Bytes";
        double kb = 1024.0, mb = kb * kb, gb = mb * kb;
        if (bytes >= gb) return format.format(bytes / gb) + " GB";
        if (bytes >= mb) return format.format(bytes / mb) + " MB";
        if (bytes >= kb) return format.format(bytes / kb) + " KB";
        return format.format(bytes) + " Bytes";
    }

    private void runSimulation() {
        try {
            int blockCount = Integer.parseInt(blockCountField.getText().trim());
            int processCount = Integer.parseInt(processCountField.getText().trim());
            if (blockCount <= 0 || processCount <= 0) throw new NumberFormatException();
            double[] blocks = parseSizes(blockSizesField.getText(), "Bytes");
            double[] processes = parseSizes(processSizesField.getText(), "Bytes");
            if (blockCount != blocks.length || processCount != processes.length) {
                JOptionPane.showMessageDialog(this,
                        "Please check the number of blocks and processes.",
                        "Count mismatch", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int[][] allocations = {
                firstFit(blocks, processes),
                bestFit(blocks, processes),
                worstFit(blocks, processes)
            };
            for (int alg = 0; alg < allocations.length; alg++) {
                double[] remaining = blocks.clone();
                DefaultTableModel model = resultModels[alg];
                model.setRowCount(0);
                int allocatedCount = 0;
                for (int i = 0; i < processes.length; i++) {
                    int blockIndex = allocations[alg][i];
                    String allocatedBlock = "Not Allocated";
                    String left = "-";
                    String status = "Not Allocated";
                    if (blockIndex >= 0) {
                        remaining[blockIndex] -= processes[i];
                        if (remaining[blockIndex] < 0 && remaining[blockIndex] > -1e-7) {
                            remaining[blockIndex] = 0;
                        }
                        allocatedBlock = "B" + (blockIndex + 1);
                        left = formatSize(remaining[blockIndex]);
                        status = "Allocated";
                        allocatedCount++;
                    }
                    model.addRow(new Object[]{"P" + (i + 1), formatSize(processes[i]),
                        allocatedBlock, left, status});
                }
                resultSummaries[alg].setText("Allocated: " + allocatedCount + " of " + processes.length + " processes");
                // Enlarge tables for more rows (up to a readable maximum), retaining scroll for larger data.
                int tableHeight = Math.min(245, Math.max(145, processes.length * 27 + 30));
                cards[alg].setPreferredSize(new Dimension(950, tableHeight + 100));
            }
            statusLabel.setText("Finished: First Fit, Best Fit, and Worst Fit using the same inputs.");
            revalidate();
            repaint();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Please enter valid positive numbers. Separate sizes with commas; units may be Bytes, KB, MB, or GB.",
                    "Invalid Input", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Same allocation logic as the original code: remaining space can be reused.
    public static int[] firstFit(double[] blocks, double[] processes) {
        double[] remaining = blocks.clone();
        int[] allocation = new int[processes.length];
        Arrays.fill(allocation, -1);
        for (int i = 0; i < processes.length; i++) {
            for (int j = 0; j < remaining.length; j++) {
                if (remaining[j] >= processes[i]) {
                    allocation[i] = j;
                    remaining[j] -= processes[i];
                    break;
                }
            }
        }
        return allocation;
    }

    public static int[] bestFit(double[] blocks, double[] processes) {
        double[] remaining = blocks.clone();
        int[] allocation = new int[processes.length];
        Arrays.fill(allocation, -1);
        for (int i = 0; i < processes.length; i++) {
            int bestIndex = -1;
            for (int j = 0; j < remaining.length; j++) {
                if (remaining[j] >= processes[i] &&
                        (bestIndex == -1 || remaining[j] < remaining[bestIndex])) {
                    bestIndex = j;
                }
            }
            if (bestIndex != -1) {
                allocation[i] = bestIndex;
                remaining[bestIndex] -= processes[i];
            }
        }
        return allocation;
    }

    public static int[] worstFit(double[] blocks, double[] processes) {
        double[] remaining = blocks.clone();
        int[] allocation = new int[processes.length];
        Arrays.fill(allocation, -1);
        for (int i = 0; i < processes.length; i++) {
            int worstIndex = -1;
            for (int j = 0; j < remaining.length; j++) {
                if (remaining[j] >= processes[i] &&
                        (worstIndex == -1 || remaining[j] > remaining[worstIndex])) {
                    worstIndex = j;
                }
            }
            if (worstIndex != -1) {
                allocation[i] = worstIndex;
                remaining[worstIndex] -= processes[i];
            }
        }
        return allocation;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MemoryAllocationGUI().setVisible(true));
    }
}





