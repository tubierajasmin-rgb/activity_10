import java.awt.*;
import java.awt.event.*;
import java.text.DecimalFormat;
import javax.swing.*;

public class MJNBookStore extends JFrame implements ActionListener {
    private static final String[] TITLES = {"Everyday English", "Integrated Mathematics", "Wonders of Science"};
    private static final String[] LEVELS = {"", "NURSERY", "KINDER", "PREP"};
    private static final double[] PRICES = {0.0, 150.0, 200.0, 250.0};
    private static final DecimalFormat FMT = new DecimalFormat("0.00");

    private final JCheckBox[] chkBook = new JCheckBox[3];
    private final JComboBox<String>[] cboLevel = new JComboBox[3];
    private final JTextField[] txtPrice = new JTextField[3];
    private final JTextField[] txtQty = new JTextField[3];
    private final JTextField[] txtSub = new JTextField[3];
    private final JPanel[] cards = new JPanel[3];

    private final JTextField txtTotal = new JTextField(12);
    private final JButton btnCompute = new JButton("COMPUTE");
    private final JButton btnClear = new JButton("CLEAR");

    public MJNBookStore() {
        super("MJN Book Store");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));

        JPanel list = new JPanel(new GridLayout(3, 1, 8, 8));
        list.setBorder(BorderFactory.createEmptyBorder(10, 12, 4, 12));

        for (int i = 0; i < 3; i++) {
            chkBook[i] = new JCheckBox(TITLES[i]);
            cboLevel[i] = new JComboBox<>(LEVELS);
            txtPrice[i] = new JTextField(7);
            txtQty[i] = new JTextField(7);
            txtSub[i] = new JTextField(8);
            txtPrice[i].setEditable(false);
            txtSub[i].setEditable(false);

            chkBook[i].addActionListener(this);
            cboLevel[i].addActionListener(this);

            JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
            row.add(new JLabel("Level:"));
            row.add(cboLevel[i]);
            row.add(new JLabel("Unit Price:"));
            row.add(txtPrice[i]);
            row.add(new JLabel("Quantity:"));
            row.add(txtQty[i]);
            row.add(new JLabel("Sub-Total:"));
            row.add(txtSub[i]);

            cards[i] = new JPanel(new BorderLayout());
            cards[i].setBorder(BorderFactory.createTitledBorder("Book Item"));
            cards[i].add(chkBook[i], BorderLayout.NORTH);
            cards[i].add(row, BorderLayout.CENTER);
            list.add(cards[i]);
        }

        txtTotal.setEditable(false);
        btnCompute.addActionListener(this);
        btnClear.addActionListener(this);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 8));
        bottom.add(btnCompute);
        bottom.add(btnClear);
        bottom.add(new JLabel("Total Amount:"));
        bottom.add(txtTotal);

        add(list, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        resetForm();
        pack();
        setResizable(false);
        setLocationRelativeTo(null);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();
        if (src == btnCompute) {
            computeAll();
            return;
        }
        if (src == btnClear) {
            resetForm();
            return;
        }
        for (int i = 0; i < 3; i++) {
            if (src == chkBook[i]) {
                toggleRow(i);
                return;
            }
            if (src == cboLevel[i]) {
                int idx = cboLevel[i].getSelectedIndex();
                txtPrice[i].setText(idx > 0 ? FMT.format(PRICES[idx]) : "");
                txtSub[i].setText("");
                txtTotal.setText("");
                return;
            }
        }
    }

    private void toggleRow(int i) {
        boolean on = chkBook[i].isSelected();
        cboLevel[i].setEnabled(on);
        txtQty[i].setEnabled(on);
        cards[i].setBackground(on ? new Color(235, 245, 255) : UIManager.getColor("Panel.background"));
        if (!on) {
            cboLevel[i].setSelectedIndex(0);
            txtPrice[i].setText("");
            txtQty[i].setText("");
            txtSub[i].setText("");
            txtTotal.setText("");
        }
    }

    private void computeAll() {
        double total = 0.0;
        for (int i = 0; i < 3; i++) {
            if (!chkBook[i].isSelected()) {
                txtSub[i].setText("");
                continue;
            }
            int lvl = cboLevel[i].getSelectedIndex();
            if (lvl <= 0) {
                JOptionPane.showMessageDialog(this, "Select a Level for " + TITLES[i] + ".");
                return;
            }
            int qty;
            try {
                qty = Integer.parseInt(txtQty[i].getText().trim());
                if (qty <= 0) throw new NumberFormatException();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Input a correct positive integer for Quantity in " + TITLES[i] + ".");
                return;
            }
            double sub = PRICES[lvl] * qty;
            txtSub[i].setText(FMT.format(sub));
            total += sub;
        }
        txtTotal.setText(FMT.format(total));
    }

    private void resetForm() {
        for (int i = 0; i < 3; i++) {
            chkBook[i].setEnabled(true);
            chkBook[i].setSelected(false);
            txtPrice[i].setEnabled(false);
            txtSub[i].setEnabled(false);
            toggleRow(i);
        }
        txtTotal.setEnabled(false);
        txtTotal.setText("");
        btnCompute.setEnabled(true);
        btnClear.setEnabled(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MJNBookStore().setVisible(true));
    }
}