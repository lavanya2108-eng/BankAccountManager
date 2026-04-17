package com.bank.app;

import com.formdev.flatlaf.FlatLightLaf;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;
import java.util.Collection;

/**
 * Main application class with a modern, premium Swing UI.
 * Uses FlatLaf for a contemporary look and feel.
 */
public class BankApp extends JFrame {

    private final BankService bankService;
    private final CardLayout cardLayout;
    private final JPanel mainPanel;

    // Brand colors
    private static final Color PRIMARY = new Color(79, 70, 229);       // Indigo
    private static final Color PRIMARY_LIGHT = new Color(129, 120, 248);
    private static final Color BG = new Color(248, 249, 252);
    private static final Color CARD_BG = Color.WHITE;
    private static final Color TEXT_PRIMARY = new Color(30, 30, 60);
    private static final Color TEXT_SECONDARY = new Color(120, 120, 150);
    private static final Color SUCCESS = new Color(16, 185, 129);
    private static final Color DANGER = new Color(239, 68, 68);
    private static final Color BORDER = new Color(226, 232, 240);

    /**
     * Entry point for the application.
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        FlatLightLaf.setup();
        UIManager.put("Button.arc", 12);
        UIManager.put("TextComponent.arc", 10);
        UIManager.put("Component.arc", 10);
        UIManager.put("ScrollBar.width", 8);
        SwingUtilities.invokeLater(() -> new BankApp().setVisible(true));
    }

    /** Constructs the BankApp frame and initializes all screens. */
    public BankApp() {
        bankService = new BankService();
        setTitle("Bank Account Manager v1.0");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(520, 700);
        setMinimumSize(new Dimension(480, 650));
        setLocationRelativeTo(null);
        setBackground(BG);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        mainPanel.setBackground(BG);

        mainPanel.add(createSplashScreen(), "splash");
        mainPanel.add(createDashboard(), "dashboard");
        mainPanel.add(createAccountScreen(), "create");
        mainPanel.add(createDepositScreen(), "deposit");
        mainPanel.add(createWithdrawScreen(), "withdraw");
        mainPanel.add(createTransferScreen(), "transfer");
        mainPanel.add(createStatementScreen(), "statement");

        setContentPane(mainPanel);
        cardLayout.show(mainPanel, "splash");
    }

    // ─── Splash / Opening Screen ───────────────────────────────────────

    private JPanel createSplashScreen() {
        JPanel panel = new GradientPanel(PRIMARY, PRIMARY_LIGHT);
        panel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0; gbc.insets = new Insets(6, 0, 6, 0);

        JLabel title = styledLabel("Bank Account Manager", 28, true, Color.WHITE);
        JLabel version = styledLabel("v1.0", 14, false, new Color(255,255,255,180));
        JLabel name = styledLabel("Lavanya Arora", 20, true, Color.WHITE);
        JLabel sap = styledLabel("SAP ID: 590016996", 14, false, new Color(255,255,255,200));

        gbc.gridy = 0; panel.add(title, gbc);
        gbc.gridy = 1; panel.add(version, gbc);
        gbc.gridy = 2; gbc.insets = new Insets(30, 0, 4, 0); panel.add(name, gbc);
        gbc.gridy = 3; gbc.insets = new Insets(0, 0, 30, 0); panel.add(sap, gbc);

        RoundedButton startBtn = new RoundedButton("Start →", Color.WHITE, PRIMARY);
        startBtn.setFont(new Font("SansSerif", Font.BOLD, 16));
        startBtn.setPreferredSize(new Dimension(200, 48));
        startBtn.addActionListener(e -> fadeToScreen("dashboard"));
        gbc.gridy = 4; gbc.insets = new Insets(10, 0, 0, 0);
        panel.add(startBtn, gbc);

        return panel;
    }

    // ─── Dashboard ─────────────────────────────────────────────────────

    private JPanel createDashboard() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BG);

        // Header
        JPanel header = new JPanel();
        header.setBackground(PRIMARY);
        header.setPreferredSize(new Dimension(0, 70));
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setBorder(new EmptyBorder(15, 20, 10, 20));
        JLabel h = styledLabel("Dashboard", 22, true, Color.WHITE);
        h.setAlignmentX(Component.LEFT_ALIGNMENT);
        header.add(h);
        JLabel sub = styledLabel("Manage your accounts", 12, false, new Color(255,255,255,180));
        sub.setAlignmentX(Component.LEFT_ALIGNMENT);
        header.add(sub);
        panel.add(header, BorderLayout.NORTH);

        // Menu cards
        JPanel grid = new JPanel(new GridLayout(3, 2, 16, 16));
        grid.setBackground(BG);
        grid.setBorder(new EmptyBorder(24, 24, 24, 24));

        grid.add(menuCard("➕", "Create Account", "create"));
        grid.add(menuCard("💰", "Deposit", "deposit"));
        grid.add(menuCard("🏧", "Withdraw", "withdraw"));
        grid.add(menuCard("🔄", "Transfer", "transfer"));
        grid.add(menuCard("📊", "Statement", "statement"));

        // Placeholder card
        JPanel info = new JPanel(new GridBagLayout());
        info.setBackground(CARD_BG);
        info.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER, 1, true),
                new EmptyBorder(12, 12, 12, 12)));
        JLabel infoLabel = styledLabel("v1.0", 12, false, TEXT_SECONDARY);
        info.add(infoLabel);
        grid.add(info);

        panel.add(grid, BorderLayout.CENTER);
        return panel;
    }

    private JPanel menuCard(String emoji, String label, String screen) {
        JPanel card = new JPanel(new GridBagLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 18, 18));
                g2.dispose();
            }
        };
        card.setOpaque(false);
        card.setBackground(CARD_BG);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER, 1, true),
                new EmptyBorder(16, 12, 16, 12)));
        card.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0; gbc.gridy = 0;
        JLabel emojiLbl = new JLabel(emoji);
        emojiLbl.setFont(new Font("SansSerif", Font.PLAIN, 28));
        card.add(emojiLbl, gbc);

        gbc.gridy = 1; gbc.insets = new Insets(8, 0, 0, 0);
        card.add(styledLabel(label, 13, true, TEXT_PRIMARY), gbc);

        card.addMouseListener(new MouseAdapter() {
            Color orig = CARD_BG;
            @Override public void mouseEntered(MouseEvent e) { card.setBackground(new Color(238, 242, 255)); card.repaint(); }
            @Override public void mouseExited(MouseEvent e) { card.setBackground(orig); card.repaint(); }
            @Override public void mouseClicked(MouseEvent e) { fadeToScreen(screen); }
        });

        return card;
    }

    // ─── Feature Screens ───────────────────────────────────────────────

    private JPanel createAccountScreen() {
        JPanel p = formPanel("Create Account");
        JTextField nameField = styledField("Account Holder Name");
        JTextField balanceField = styledField("Initial Balance (₹)");
        JTextField rateField = styledField("Interest Rate (%)");
        JLabel result = styledLabel("", 12, false, SUCCESS);

        addField(p, "Holder Name", nameField);
        addField(p, "Initial Balance", balanceField);
        addField(p, "Interest Rate (%)", rateField);

        RoundedButton btn = actionButton("Create Account");
        btn.addActionListener(e -> {
            try {
                String name = requireNonEmpty(nameField.getText(), "Holder name");
                double bal = parsePositiveDouble(balanceField.getText(), "Initial balance");
                double rate = parsePositiveDouble(rateField.getText(), "Interest rate");
                Account acc = bankService.createAccount(name, bal, rate);
                result.setForeground(SUCCESS);
                result.setText("✅ Created: " + acc.getAccountNumber());
                nameField.setText(""); balanceField.setText(""); rateField.setText("");
            } catch (Exception ex) { showError(ex.getMessage()); }
        });
        GridBagConstraints gbc = fieldGbc(4);
        gbc.insets = new Insets(20, 40, 4, 40);
        p.add(btn, gbc);
        gbc.gridy = 5; gbc.insets = new Insets(4, 40, 4, 40);
        p.add(result, gbc);
        addBackButton(p, 6);
        return wrapWithHeader(p, "Create Account");
    }

    private JPanel createDepositScreen() {
        JPanel p = formPanel("Deposit Money");
        JTextField accField = styledField("Account Number");
        JTextField amtField = styledField("Amount (₹)");
        JLabel result = styledLabel("", 12, false, SUCCESS);

        addField(p, "Account Number", accField);
        addField(p, "Amount", amtField);

        RoundedButton btn = actionButton("Deposit");
        btn.addActionListener(e -> {
            try {
                String accNo = requireNonEmpty(accField.getText(), "Account number");
                double amt = parsePositiveDouble(amtField.getText(), "Amount");
                Account acc = bankService.getAccount(accNo);
                acc.deposit(amt);
                result.setForeground(SUCCESS);
                result.setText(String.format("✅ Deposited ₹%.2f | Balance: ₹%.2f", amt, acc.getBalance()));
                amtField.setText("");
            } catch (Exception ex) { showError(ex.getMessage()); }
        });
        GridBagConstraints gbc = fieldGbc(3);
        gbc.insets = new Insets(20, 40, 4, 40);
        p.add(btn, gbc);
        gbc.gridy = 4; gbc.insets = new Insets(4, 40, 4, 40);
        p.add(result, gbc);
        addBackButton(p, 5);
        return wrapWithHeader(p, "Deposit Money");
    }

    private JPanel createWithdrawScreen() {
        JPanel p = formPanel("Withdraw Money");
        JTextField accField = styledField("Account Number");
        JTextField amtField = styledField("Amount (₹)");
        JLabel result = styledLabel("", 12, false, SUCCESS);

        addField(p, "Account Number", accField);
        addField(p, "Amount", amtField);

        RoundedButton btn = actionButton("Withdraw");
        btn.addActionListener(e -> {
            try {
                String accNo = requireNonEmpty(accField.getText(), "Account number");
                double amt = parsePositiveDouble(amtField.getText(), "Amount");
                Account acc = bankService.getAccount(accNo);
                acc.withdraw(amt);
                result.setForeground(SUCCESS);
                result.setText(String.format("✅ Withdrew ₹%.2f | Balance: ₹%.2f", amt, acc.getBalance()));
                amtField.setText("");
            } catch (Exception ex) { showError(ex.getMessage()); }
        });
        GridBagConstraints gbc = fieldGbc(3);
        gbc.insets = new Insets(20, 40, 4, 40);
        p.add(btn, gbc);
        gbc.gridy = 4; gbc.insets = new Insets(4, 40, 4, 40);
        p.add(result, gbc);
        addBackButton(p, 5);
        return wrapWithHeader(p, "Withdraw Money");
    }

    private JPanel createTransferScreen() {
        JPanel p = formPanel("Transfer Money");
        JTextField fromField = styledField("From Account");
        JTextField toField = styledField("To Account");
        JTextField amtField = styledField("Amount (₹)");
        JLabel result = styledLabel("", 12, false, SUCCESS);

        addField(p, "From Account", fromField);
        addField(p, "To Account", toField);
        addField(p, "Amount", amtField);

        RoundedButton btn = actionButton("Transfer");
        btn.addActionListener(e -> {
            try {
                String from = requireNonEmpty(fromField.getText(), "From account");
                String to = requireNonEmpty(toField.getText(), "To account");
                double amt = parsePositiveDouble(amtField.getText(), "Amount");
                bankService.transfer(from, to, amt);
                result.setForeground(SUCCESS);
                result.setText(String.format("✅ Transferred ₹%.2f", amt));
                amtField.setText("");
            } catch (Exception ex) { showError(ex.getMessage()); }
        });
        GridBagConstraints gbc = fieldGbc(4);
        gbc.insets = new Insets(20, 40, 4, 40);
        p.add(btn, gbc);
        gbc.gridy = 5; gbc.insets = new Insets(4, 40, 4, 40);
        p.add(result, gbc);
        addBackButton(p, 6);
        return wrapWithHeader(p, "Transfer Money");
    }

    private JPanel createStatementScreen() {
        JPanel p = formPanel("View Statement");
        JTextField accField = styledField("Account Number");
        JTextArea area = new JTextArea(10, 30);
        area.setEditable(false);
        area.setFont(new Font("Monospaced", Font.PLAIN, 12));
        area.setBackground(new Color(248, 250, 252));
        area.setBorder(new EmptyBorder(10, 10, 10, 10));
        JScrollPane scroll = new JScrollPane(area);
        scroll.setBorder(BorderFactory.createLineBorder(BORDER));

        addField(p, "Account Number", accField);

        RoundedButton btn = actionButton("View");
        btn.addActionListener(e -> {
            try {
                String accNo = requireNonEmpty(accField.getText(), "Account number");
                Account acc = bankService.getAccount(accNo);
                StringBuilder sb = new StringBuilder();
                sb.append("Account: ").append(acc.getAccountNumber()).append("\n");
                sb.append("Holder:  ").append(acc.getHolderName()).append("\n");
                sb.append("Type:    ").append(acc.getAccountType()).append("\n");
                sb.append("Balance: ₹").append(String.format("%.2f", acc.getBalance())).append("\n");
                sb.append("─".repeat(36)).append("\n");
                for (String t : acc.getTransactionHistory()) sb.append(t).append("\n");
                area.setText(sb.toString());
            } catch (Exception ex) { showError(ex.getMessage()); }
        });
        GridBagConstraints gbc = fieldGbc(2);
        gbc.insets = new Insets(16, 40, 4, 40);
        p.add(btn, gbc);
        gbc.gridy = 3; gbc.insets = new Insets(8, 40, 4, 40); gbc.fill = GridBagConstraints.BOTH; gbc.weighty = 1;
        p.add(scroll, gbc);
        gbc.weighty = 0; gbc.fill = GridBagConstraints.HORIZONTAL;
        addBackButton(p, 4);
        return wrapWithHeader(p, "View Statement");
    }

    // ─── UI Helpers ────────────────────────────────────────────────────

    private JPanel formPanel(String title) {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(BG);
        return p;
    }

    private JPanel wrapWithHeader(JPanel body, String title) {
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(BG);
        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 18));
        header.setBackground(PRIMARY);
        header.setPreferredSize(new Dimension(0, 60));
        header.add(styledLabel(title, 20, true, Color.WHITE));
        wrapper.add(header, BorderLayout.NORTH);
        wrapper.add(body, BorderLayout.CENTER);
        return wrapper;
    }

    private void addField(JPanel panel, String label, JTextField field) {
        int row = panel.getComponentCount() / 2;
        GridBagConstraints gbc = fieldGbc(row);
        gbc.insets = new Insets(row == 0 ? 24 : 4, 40, 0, 40);
        panel.add(styledLabel(label, 12, true, TEXT_SECONDARY), gbc);
        gbc.gridy = row * 2 + 1; // odd rows for fields
        // recalculate: we need sequential gridy
        // Simplified: just use component count
        int idx = panel.getComponentCount();
        gbc.gridy = idx;
        gbc.insets = new Insets(2, 40, 12, 40);
        panel.add(field, gbc);
    }

    // Fix: use explicit gridy tracking
    private GridBagConstraints fieldGbc(int gridy) {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0; gbc.gridy = gridy;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;
        return gbc;
    }

    private void addField(JPanel panel, String label, JTextField field, int labelRow, int fieldRow) {
        GridBagConstraints gbc = fieldGbc(labelRow);
        gbc.insets = new Insets(labelRow == 0 ? 24 : 4, 40, 0, 40);
        panel.add(styledLabel(label, 12, true, TEXT_SECONDARY), gbc);
        gbc.gridy = fieldRow;
        gbc.insets = new Insets(2, 40, 12, 40);
        panel.add(field, gbc);
    }

    private void addBackButton(JPanel panel, int gridy) {
        RoundedButton back = new RoundedButton("← Back", new Color(241, 245, 249), TEXT_PRIMARY);
        back.addActionListener(e -> fadeToScreen("dashboard"));
        GridBagConstraints gbc = fieldGbc(gridy + 6); // offset to avoid collisions
        gbc.insets = new Insets(16, 40, 24, 40);
        gbc.anchor = GridBagConstraints.PAGE_END;
        panel.add(back, gbc);
    }

    private JTextField styledField(String placeholder) {
        JTextField field = new JTextField();
        field.setFont(new Font("SansSerif", Font.PLAIN, 14));
        field.setPreferredSize(new Dimension(0, 40));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER, 1, true),
                new EmptyBorder(6, 12, 6, 12)));
        field.setToolTipText(placeholder);
        // Placeholder text
        field.setForeground(TEXT_SECONDARY);
        field.setText(placeholder);
        field.addFocusListener(new FocusAdapter() {
            @Override public void focusGained(FocusEvent e) {
                if (field.getText().equals(placeholder)) { field.setText(""); field.setForeground(TEXT_PRIMARY); }
            }
            @Override public void focusLost(FocusEvent e) {
                if (field.getText().isEmpty()) { field.setText(placeholder); field.setForeground(TEXT_SECONDARY); }
            }
        });
        return field;
    }

    private RoundedButton actionButton(String text) {
        RoundedButton btn = new RoundedButton(text, PRIMARY, Color.WHITE);
        btn.setFont(new Font("SansSerif", Font.BOLD, 14));
        btn.setPreferredSize(new Dimension(0, 44));
        return btn;
    }

    private JLabel styledLabel(String text, int size, boolean bold, Color color) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("SansSerif", bold ? Font.BOLD : Font.PLAIN, size));
        l.setForeground(color);
        return l;
    }

    private void showError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Error", JOptionPane.ERROR_MESSAGE);
    }

    private String requireNonEmpty(String val, String fieldName) {
        if (val == null || val.isBlank() || val.equals(fieldName)) {
            throw new IllegalArgumentException(fieldName + " cannot be empty.");
        }
        return val.trim();
    }

    private double parsePositiveDouble(String val, String fieldName) {
        try {
            double d = Double.parseDouble(val);
            if (d < 0) throw new IllegalArgumentException(fieldName + " cannot be negative.");
            return d;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(fieldName + " must be a valid number.");
        }
    }

    private void fadeToScreen(String name) {
        // Simple fade transition
        Timer fadeOut = new Timer(15, null);
        final float[] alpha = {1f};
        mainPanel.setOpaque(false);
        fadeOut.addActionListener(e -> {
            alpha[0] -= 0.1f;
            if (alpha[0] <= 0) {
                fadeOut.stop();
                cardLayout.show(mainPanel, name);
                Timer fadeIn = new Timer(15, null);
                final float[] a2 = {0f};
                fadeIn.addActionListener(e2 -> {
                    a2[0] += 0.1f;
                    if (a2[0] >= 1f) { fadeIn.stop(); }
                });
                fadeIn.start();
            }
        });
        fadeOut.start();
        // fallback immediate switch
        Timer fallback = new Timer(200, e -> cardLayout.show(mainPanel, name));
        fallback.setRepeats(false);
        fallback.start();
    }

    // ─── Custom Components ─────────────────────────────────────────────

    /**
     * A gradient panel for the splash screen.
     */
    static class GradientPanel extends JPanel {
        private final Color c1, c2;
        GradientPanel(Color c1, Color c2) { this.c1 = c1; this.c2 = c2; setOpaque(false); }
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
            g2.setPaint(new GradientPaint(0, 0, c1, getWidth(), getHeight(), c2));
            g2.fillRect(0, 0, getWidth(), getHeight());
            super.paintComponent(g);
        }
    }

    /**
     * A rounded button with hover animation.
     */
    static class RoundedButton extends JButton {
        private Color bg, fg, hoverBg;
        RoundedButton(String text, Color bg, Color fg) {
            super(text);
            this.bg = bg; this.fg = fg;
            this.hoverBg = bg.darker();
            setForeground(fg);
            setFont(new Font("SansSerif", Font.BOLD, 13));
            setFocusPainted(false);
            setBorderPainted(false);
            setContentAreaFilled(false);
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            addMouseListener(new MouseAdapter() {
                @Override public void mouseEntered(MouseEvent e) { repaint(); }
                @Override public void mouseExited(MouseEvent e) { repaint(); }
            });
        }
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            Color c = getModel().isRollover() ? hoverBg : bg;
            g2.setColor(c);
            g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 14, 14));
            g2.dispose();
            super.paintComponent(g);
        }
    }
}
