import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;
import java.sql.*;
import dao.connectionProvider;

public class LoginNew extends JFrame {

    private JTextField emailField;
    private JPasswordField passwordField;
    private JButton loginButton, closeButton;
    private JPanel titleBar, blackPanel, yellowPanel;
    private Point initialClick;

    public LoginNew() {
        getRootPane().setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        setTitle("Login Page");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setUndecorated(true);
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setLayout(null);

        getContentPane().setBackground(Color.DARK_GRAY); // نفس لون TitleBar
        setShape(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 50, 50));

        // ================= Title Bar =================
        titleBar = new JPanel();
        titleBar.setBackground(Color.DARK_GRAY);
        titleBar.setBounds(0, 0, getWidth(), 30);
        titleBar.setLayout(new BorderLayout());
        add(titleBar);

        // Panel للأزرار على اليمين
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        buttonPanel.setOpaque(false);

        JButton topMin = new RoundedButton("_");
        JButton topMax = new RoundedButton("▢");
        JButton topClose = new RoundedButton("×");

        customizeTitleButton(topMin, Color.WHITE, Color.LIGHT_GRAY);
        customizeTitleButton(topMax, Color.WHITE, Color.LIGHT_GRAY);
        customizeTitleButton(topClose, Color.WHITE, Color.RED);

        topMin.addActionListener(e -> setState(JFrame.ICONIFIED));

        final Rectangle[] normalBounds = {getBounds()};
        final boolean[] isMaximized = {false};
        topMax.addActionListener(e -> {
            if (!isMaximized[0]) {
                normalBounds[0] = getBounds();
                GraphicsEnvironment env = GraphicsEnvironment.getLocalGraphicsEnvironment();
                Rectangle screenBounds = env.getMaximumWindowBounds();
                setBounds(screenBounds);
                isMaximized[0] = true;
            } else {
                setBounds(normalBounds[0]);
                isMaximized[0] = false;
            }
        });

        topClose.addActionListener(e -> System.exit(0));

        buttonPanel.add(topMin);
        buttonPanel.add(topMax);
        buttonPanel.add(topClose);
        titleBar.add(buttonPanel, BorderLayout.EAST);

        // سحب الفورم بالماوس
        titleBar.addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent e) {
                initialClick = e.getPoint();
            }
        });
        titleBar.addMouseMotionListener(new MouseMotionAdapter() {
            public void mouseDragged(MouseEvent e) {
                int thisX = getLocation().x;
                int thisY = getLocation().y;
                int xMoved = e.getX() - initialClick.x;
                int yMoved = e.getY() - initialClick.y;
                setLocation(thisX + xMoved, thisY + yMoved);
            }
        });

        // ================= Panels =================
        blackPanel = new JPanel();
        blackPanel.setBackground(Color.BLACK);
        blackPanel.setLayout(null);
        add(blackPanel);

        yellowPanel = new JPanel();
        yellowPanel.setBackground(new Color(250, 210, 0));
        yellowPanel.setLayout(null);
        add(yellowPanel);

        JLabel welcomeText = new JLabel("WELCOME BACK", SwingConstants.CENTER);
        welcomeText.setForeground(Color.WHITE);
        welcomeText.setFont(new Font("Segoe UI", Font.BOLD, 40));
        blackPanel.add(welcomeText);

        ImageIcon icon = new ImageIcon(getClass().getResource("/image/IMG_20250220_163621_499.png"));
        Image img = icon.getImage().getScaledInstance(350, 350, Image.SCALE_SMOOTH);
        JLabel imageLabel = new JLabel(new ImageIcon(img));
        blackPanel.add(imageLabel);

        JLabel loginLabel = new JLabel("Login", SwingConstants.CENTER);
        loginLabel.setFont(new Font("Segoe UI", Font.BOLD, 36));
        loginLabel.setForeground(Color.BLACK);
        yellowPanel.add(loginLabel);

        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        yellowPanel.add(emailLabel);

        emailField = new RoundedTextField(20);
        emailField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        yellowPanel.add(emailField);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        yellowPanel.add(passwordLabel);

        passwordField = new RoundedPasswordField(20);
        passwordField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        yellowPanel.add(passwordField);

        loginButton = new RoundedButton("Login");
        loginButton.setFont(new Font("Segoe UI", Font.BOLD, 16));
        loginButton.addActionListener(this::loginAction);
        yellowPanel.add(loginButton);

        closeButton = new RoundedButton("Close");
        closeButton.setFont(new Font("Segoe UI", Font.BOLD, 16));
        closeButton.addActionListener(this::closeAction);
        yellowPanel.add(closeButton);

        // ================= ComponentListener لتحديث كل حاجة عند تغيير الحجم =================
        addComponentListener(new ComponentAdapter() {
            public void componentResized(ComponentEvent e) {
                int width = getWidth();
                int height = getHeight();

                setShape(new RoundRectangle2D.Double(0, 0, width, height, 50, 50));

                blackPanel.setBounds(0, 30, (int) (width * 0.7), height - 30);
                yellowPanel.setBounds((int) (width * 0.7), 30, (int) (width * 0.3), height - 30);

                welcomeText.setBounds(0, 80, blackPanel.getWidth(), 60);
                imageLabel.setBounds((blackPanel.getWidth() - 350) / 2, 150, 350, 350);

                loginLabel.setBounds(0, 80, yellowPanel.getWidth(), 50);
                emailLabel.setBounds(20, 150, yellowPanel.getWidth() - 40, 30);
                emailField.setBounds(20, 190, yellowPanel.getWidth() - 40, 35);
                passwordLabel.setBounds(20, 240, yellowPanel.getWidth() - 40, 30);
                passwordField.setBounds(20, 280, yellowPanel.getWidth() - 40, 35);
                loginButton.setBounds(20, 340, yellowPanel.getWidth() - 40, 40);
                closeButton.setBounds(20, 400, yellowPanel.getWidth() - 40, 40);
            }
        });
    }

    private void customizeTitleButton(JButton btn, Color defaultColor, Color hoverColor) {
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setBackground(Color.DARK_GRAY);
        btn.setForeground(defaultColor);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(MouseEvent evt) {
                btn.setBackground(hoverColor);
            }

            public void mouseExited(MouseEvent evt) {
                btn.setBackground(Color.DARK_GRAY);
            }
        });
    }

    private void loginAction(ActionEvent evt) {
        String email = emailField.getText().trim();
        String password = new String(passwordField.getPassword());
        loginButton.setEnabled(false);
        int temp = 0;

        String sql = "SELECT userRole FROM appuser WHERE email=? AND password=? AND status='Active' LIMIT 1";
        try (Connection conn = connectionProvider.getCon(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    temp = 1;
                    String role = rs.getString("userRole");
                    SwingUtilities.invokeLater(() -> {
                        setVisible(false);
                        new Home(role).setVisible(true);
                    });
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, e);
        } finally {
            if (temp == 0) {
                JOptionPane.showMessageDialog(this, "Incorrect Email or Password");
                loginButton.setEnabled(true);
            }
        }
    }

    private void closeAction(ActionEvent evt) {
        int a = JOptionPane.showConfirmDialog(this, "Do you want to close the application?", "Select", JOptionPane.YES_NO_OPTION);
        if (a == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }

    class RoundedTextField extends JTextField {

        private int arc = 30;

        public RoundedTextField(int columns) {
            super(columns);
            setOpaque(false);
            setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        }

        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(getBackground());
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), arc, arc);
            super.paintComponent(g2);
            g2.dispose();
        }

        protected void paintBorder(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(getForeground());
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, arc, arc);
            g2.dispose();
        }
    }

    class RoundedPasswordField extends JPasswordField {

        private int arc = 30;

        public RoundedPasswordField(int columns) {
            super(columns);
            setOpaque(false);
            setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        }

        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(getBackground());
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), arc, arc);
            super.paintComponent(g2);
            g2.dispose();
        }

        protected void paintBorder(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(getForeground());
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, arc, arc);
            g2.dispose();
        }
    }

    class RoundedButton extends JButton {

        private int arc = 30;

        public RoundedButton(String text) {
            super(text);
            setFocusPainted(false);
            setContentAreaFilled(false);
            setBorderPainted(false);
        }

        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(getModel().isArmed() ? getBackground().darker() : getBackground());
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), arc, arc);
            super.paintComponent(g2);
            g2.dispose();
        }

        protected void paintBorder(Graphics g) {
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginNew().setVisible(true));
    }
}
