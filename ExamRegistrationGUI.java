import java.awt.*;
import java.awt.event.*;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.swing.*;
import javax.swing.border.*;

public class ExamRegistrationGUI extends JFrame {

    // ── Palette ───────────────────────────────────────────────────────────────
    private static final Color BG        = new Color(0x0D1117);
    private static final Color CARD      = new Color(0x1C2333);
    private static final Color ACCENT    = new Color(0x58A6FF);
    private static final Color ACCENT2   = new Color(0x3FB950);
    private static final Color MUTED     = new Color(0x8B949E);
    private static final Color TEXT      = new Color(0xE6EDF3);
    private static final Color BORDER_C  = new Color(0x30363D);
    private static final Color WARN      = new Color(0xE3B341);

    // ── State codes → full names ──────────────────────────────────────────────
    private static final Map<String, String> STATES = new LinkedHashMap<>();
    static {
        STATES.put("KER","Kerala");            STATES.put("TAM","Tamil Nadu");
        STATES.put("PON","Puducherry");        STATES.put("AND","Andhra Pradesh");
        STATES.put("TEL","Telangana");         STATES.put("ODI","Odisha");
        STATES.put("CHA","Chandigarh");        STATES.put("JHA","Jharkhand");
        STATES.put("WBE","West Bengal");       STATES.put("SIK","Sikkim");
        STATES.put("BIH","Bihar");             STATES.put("UPA","Uttar Pradesh");
        STATES.put("UTT","Uttarakhand");       STATES.put("HIM","Himachal Pradesh");
        STATES.put("LAD","Ladakh");            STATES.put("JNK","Jammu & Kashmir");
        STATES.put("PUN","Punjab");            STATES.put("CHG","Chhattisgarh");
        STATES.put("HAR","Haryana");           STATES.put("DEL","Delhi");
        STATES.put("RAJ","Rajasthan");         STATES.put("MPR","Madhya Pradesh");
        STATES.put("GUJ","Gujarat");           STATES.put("DND","Dadra & NH");
        STATES.put("MAH","Maharashtra");       STATES.put("GOA","Goa");
        STATES.put("KAR","Karnataka");         STATES.put("ASS","Assam");
        STATES.put("ARU","Arunachal Pradesh"); STATES.put("NAG","Nagaland");
        STATES.put("MAN","Manipur");           STATES.put("MIZ","Mizoram");
        STATES.put("TRI","Tripura");           STATES.put("MEG","Meghalaya");
        STATES.put("LAK","Lakshadweep");       STATES.put("ANI","Andaman & Nicobar");
    }

    // ── Widgets ───────────────────────────────────────────────────────────────
    private StyledField       nameField;
    private StyledField       ageField;
    private StyledCombo       stateCombo;
    private JComboBox<String> examCombo;
    private List<Exam>        availableExams;

    private JPanel  infoPanel;
    private JPanel  resultCard;

    // ── Constructor ───────────────────────────────────────────────────────────
    public ExamRegistrationGUI(List<Exam> exams) {
        super("Exam Registration");
        this.availableExams = exams;

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(700, 720));
        setBackground(BG);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(BG);
        root.add(buildHeader(), BorderLayout.NORTH);
        root.add(buildBody(),   BorderLayout.CENTER);

        setContentPane(root);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // ── Header ────────────────────────────────────────────────────────────────
    private JPanel buildHeader() {
        JPanel h = new JPanel(new BorderLayout()) {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setColor(BG);
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.setColor(ACCENT);
                g2.setStroke(new BasicStroke(2f));
                g2.drawLine(0, getHeight()-1, getWidth(), getHeight()-1);
                g2.dispose();
            }
        };
        h.setOpaque(false);
        h.setBorder(new EmptyBorder(26, 36, 18, 36));

        JLabel title = new JLabel("EXAM REGISTRATION");
        title.setFont(new Font("against Regular", Font.BOLD, 24));
        title.setForeground(TEXT);

        JLabel sub = new JLabel("National Selective Assessment Test  -  Seat Allotment Portal");
        sub.setFont(new Font("Elephant", Font.PLAIN, 11));
        sub.setForeground(MUTED);

        JPanel texts = new JPanel();
        texts.setLayout(new BoxLayout(texts, BoxLayout.Y_AXIS));
        texts.setOpaque(false);
        texts.add(title);
        texts.add(Box.createVerticalStrut(4));
        texts.add(sub);

        JLabel badge = new JLabel("NSAT");
        badge.setFont(new Font("Nexa Extra Light", Font.BOLD, 12));
        badge.setForeground(BG);
        badge.setBackground(ACCENT);
        badge.setOpaque(true);
        badge.setBorder(new EmptyBorder(5, 12, 5, 12));

        h.add(texts, BorderLayout.WEST);
        h.add(badge,  BorderLayout.EAST);
        return h;
    }

    // ── Body ──────────────────────────────────────────────────────────────────
    private JScrollPane buildBody() {
        JPanel body = new JPanel();
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
        body.setBackground(BG);
        body.setBorder(new EmptyBorder(24, 36, 36, 36));

        body.add(sectionLabel("01 — STUDENT DETAILS"));
        body.add(Box.createVerticalStrut(10));
        body.add(buildStudentCard());

        body.add(Box.createVerticalStrut(20));
        body.add(sectionLabel("02 — SELECT EXAM"));
        body.add(Box.createVerticalStrut(10));
        body.add(buildExamCard());

        body.add(Box.createVerticalStrut(20));
        body.add(buildRegisterButton());

        body.add(Box.createVerticalStrut(24));
        body.add(sectionLabel("03 — ALLOTMENT RESULT"));
        body.add(Box.createVerticalStrut(10));
        body.add(buildInfoPanel());

        JScrollPane scroll = new JScrollPane(body);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        scroll.setBackground(BG);
        scroll.getViewport().setBackground(BG);
        return scroll;
    }

    private JLabel sectionLabel(String text) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("Nexa Extra Light", Font.BOLD, 10));
        l.setForeground(ACCENT);
        l.setAlignmentX(LEFT_ALIGNMENT);
        return l;
    }

    // ── Student Card ──────────────────────────────────────────────────────────
    private JPanel buildStudentCard() {
        JPanel card = createCard();
        card.setLayout(new GridBagLayout());
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(8, 8, 8, 8);
        g.fill   = GridBagConstraints.HORIZONTAL;

        // Name row
        g.gridx=0; g.gridy=0; g.weightx=0; g.gridwidth=1;
        card.add(fieldLabel("Full Name"), g);
        nameField = new StyledField("");
        g.gridx=1; g.weightx=1; g.gridwidth=3;
        card.add(nameField, g);

        // Age + State row
        g.gridx=0; g.gridy=1; g.weightx=0; g.gridwidth=1;
        card.add(fieldLabel("Age"), g);
        ageField = new StyledField("");
        ageField.setPreferredSize(new Dimension(100, 38));
        g.gridx=1; g.weightx=0.25;
        card.add(ageField, g);

        g.gridx=2; g.weightx=0;
        card.add(fieldLabel("Home State"), g);
        stateCombo = new StyledCombo(STATES);
        g.gridx=3; g.weightx=0.75;
        card.add(stateCombo, g);

        return card;
    }

    // ── Exam Card — dropdown only ─────────────────────────────────────────────
    private JPanel buildExamCard() {
        JPanel card = createCard();
        card.setLayout(new GridBagLayout());
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(8, 8, 8, 8);
        g.fill   = GridBagConstraints.HORIZONTAL;

        g.gridx=0; g.gridy=0; g.weightx=0;
        card.add(fieldLabel("Available Exams"), g);

        examCombo = new JComboBox<>();
        examCombo.setFont(new Font("Nexa Extra Light", Font.PLAIN, 13));
        examCombo.setBackground(new Color(0x0D1117));
        examCombo.setForeground(TEXT);
        examCombo.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(BORDER_C, 1, true),
            new EmptyBorder(4, 6, 4, 6)
        ));
        examCombo.setPreferredSize(new Dimension(400, 38));

        if (availableExams == null || availableExams.isEmpty()) {
            examCombo.addItem("— No exams scheduled —");
        } else {
            for (Exam exam : availableExams) {
                // "Mathematics  ·  10-6-2026"
                examCombo.addItem(exam.getName() + "  ·  " + exam.getDate().showDate());
            }
        }

        g.gridx=1; g.weightx=1;
        card.add(examCombo, g);
        return card;
    }

    // ── Register Button ───────────────────────────────────────────────────────
    private JPanel buildRegisterButton() {
        JPanel wrap = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        wrap.setBackground(BG);
        wrap.setAlignmentX(LEFT_ALIGNMENT);

        JButton btn = new JButton("REGISTER & ALLOT SEAT") {
            private boolean hover;
            {
                addMouseListener(new MouseAdapter() {
                    public void mouseEntered(MouseEvent e) { hover = true;  repaint(); }
                    public void mouseExited (MouseEvent e) { hover = false; repaint(); }
                });
            }
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(hover ? new Color(0x79BBFF) : ACCENT);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                g2.setColor(BG);
                g2.setFont(getFont());
                FontMetrics fm = g2.getFontMetrics();
                g2.drawString(getText(),
                    (getWidth()  - fm.stringWidth(getText())) / 2,
                    (getHeight() + fm.getAscent() - fm.getDescent()) / 2);
                g2.dispose();
            }
            @Override protected void paintBorder(Graphics g) {}
            @Override public boolean isOpaque() { return false; }
        };
        btn.setFont(new Font("Nexa Extra Light", Font.BOLD, 13));
        btn.setPreferredSize(new Dimension(240, 44));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.addActionListener(e -> handleRegister());
        wrap.add(btn);
        return wrap;
    }

    // ── Info Panel ────────────────────────────────────────────────────────────
    private JPanel buildInfoPanel() {
        infoPanel = new JPanel(new CardLayout());
        infoPanel.setBackground(BG);
        infoPanel.setAlignmentX(LEFT_ALIGNMENT);
        infoPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 320));

        JPanel placeholder = createCard();
        placeholder.setLayout(new BorderLayout());
        JLabel ph = new JLabel("Allotment details will appear here after registration.", SwingConstants.CENTER);
        ph.setFont(new Font("Nexa Extra Light", Font.PLAIN, 12));
        ph.setForeground(MUTED);
        ph.setBorder(new EmptyBorder(32, 0, 32, 0));
        placeholder.add(ph);

        resultCard = createCard();
        resultCard.setLayout(new GridBagLayout());

        infoPanel.add(placeholder, "placeholder");
        infoPanel.add(resultCard,  "result");
        return infoPanel;
    }

    // ── Register Logic ────────────────────────────────────────────────────────
    private void handleRegister() {
        String name = nameField.getText().trim();
        if (name.isEmpty()) { showError("Please enter the student's full name."); return; }

        int age;
        try {
            age = Integer.parseInt(ageField.getText().trim());
            if (age < 16 || age > 25) throw new NumberFormatException();
        } catch (NumberFormatException ex) { showError("You must be between 16 and 25 years old."); return; }

        if (availableExams == null || availableExams.isEmpty()) {
            showError("No exams are currently scheduled."); return;
        }
        int examIdx = examCombo.getSelectedIndex();
        if (examIdx < 0) { showError("Please select an exam."); return; }
        Exam selectedExam = availableExams.get(examIdx);

        String stateCode = stateCombo.getSelectedCode();
        String stateName = STATES.get(stateCode);

        // Confirmation dialog
        String msg = "<html><body style='font-family:monospace;font-size:12px;width:260px;'>"
                   + "<b>Confirm registration details:</b><br><br>"
                   + "Name &nbsp;&nbsp;&nbsp;: " + name + "<br>"
                   + "Age &nbsp;&nbsp;&nbsp;&nbsp;: " + age + "<br>"
                   + "State &nbsp;&nbsp;: " + stateName + " (" + stateCode + ")<br>"
                   + "Exam &nbsp;&nbsp;&nbsp;: " + selectedExam.getName() + "<br>"
                   + "Date &nbsp;&nbsp;&nbsp;: " + selectedExam.getDate().showDate()
                   + "</body></html>";

        int confirm = JOptionPane.showConfirmDialog(this, msg,
            "Confirm Registration", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (confirm != JOptionPane.YES_OPTION) return;

        // Core allotment
        try {
            Student student = new Student(name, age, stateCode);
            student.studentJoins(selectedExam);

            String allottedState = student.allottedState;
            int    seat          = student.allottedSeat;

            if (allottedState.equals("None") || seat == -1) {
                showError("No seats available in any center. Registration failed.");
                return;
            }

            String  allottedName = STATES.getOrDefault(allottedState, allottedState);
            boolean relocated    = !allottedState.equals(stateCode);

            showResult(name, age, stateName, allottedName, allottedState,
                       seat, selectedExam.getName(), selectedExam.getDate().showDate(), relocated);

        } catch (Exception ex) {
            showError("Registration error: " + ex.getMessage());
        }
    }

    // ── Show Result ───────────────────────────────────────────────────────────
    private void showResult(String name, int age, String homeName,
                            String allottedName, String allottedCode,
                            int seat, String subject, String date, boolean relocated) {
        resultCard.removeAll();
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(6, 12, 6, 12);
        g.fill   = GridBagConstraints.HORIZONTAL;
        g.anchor = GridBagConstraints.WEST;
        int row  = 0;

        JLabel tick = new JLabel("✓  SEAT ALLOTTED SUCCESSFULLY");
        tick.setFont(new Font("Nexa Extra Light", Font.BOLD, 13));
        tick.setForeground(ACCENT2);
        tick.setBorder(new EmptyBorder(4, 0, 8, 0));
        g.gridx=0; g.gridy=row++; g.gridwidth=4; g.weightx=1;
        resultCard.add(tick, g);

        g.gridy=row++; resultCard.add(divider(), g);
        g.gridwidth=1; g.weightx=0;

        addRow(resultCard, g, row++, "Student Name",   name);
        addRow(resultCard, g, row++, "Age",            String.valueOf(age));
        addRow(resultCard, g, row++, "Home State",     homeName);
        addRow(resultCard, g, row++, "Exam Subject",   subject);
        addRow(resultCard, g, row++, "Exam Date",      date);

        g.gridy=row++; g.gridwidth=4; resultCard.add(divider(), g); g.gridwidth=1;

        addRow(resultCard, g, row++, "Allotted State", allottedName + " (" + allottedCode + ")");
        addRow(resultCard, g, row++, "Seat Number",    "# " + seat);

        if (relocated) {
            JLabel note = new JLabel("⚠  Home center was full — allotted to nearest available center.");
            note.setFont(new Font("Nexa Extra Light", Font.PLAIN, 11));
            note.setForeground(WARN);
            note.setBorder(new EmptyBorder(8, 0, 2, 0));
            g.gridy=row; g.gridx=0; g.gridwidth=4; g.weightx=1;
            resultCard.add(note, g);
        }

        ((CardLayout) infoPanel.getLayout()).show(infoPanel, "result");
        resultCard.revalidate();
        resultCard.repaint();
    }

    // ── Helpers ───────────────────────────────────────────────────────────────
    private void addRow(JPanel p, GridBagConstraints g, int row, String label, String value) {
        g.gridy=row;
        g.gridx=0; g.weightx=0; g.gridwidth=1;
        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("Nexa Extra Light", Font.PLAIN, 12));
        lbl.setForeground(MUTED);
        lbl.setPreferredSize(new Dimension(140, 24));
        p.add(lbl, g);

        g.gridx=1;
        JLabel sep = new JLabel(":");
        sep.setFont(new Font("Nexa Extra Light", Font.PLAIN, 12));
        sep.setForeground(BORDER_C);
        p.add(sep, g);

        g.gridx=2; g.weightx=1; g.gridwidth=2;
        JLabel val = new JLabel(value);
        val.setFont(new Font("Nexa Extra Light", Font.BOLD, 12));
        val.setForeground(TEXT);
        p.add(val, g);
    }

    private JSeparator divider() {
        JSeparator s = new JSeparator();
        s.setForeground(BORDER_C);
        s.setBackground(BORDER_C);
        return s;
    }

    private JPanel createCard() {
        JPanel card = new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(CARD);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                g2.setColor(BORDER_C);
                g2.setStroke(new BasicStroke(1f));
                g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 10, 10);
                g2.dispose();
            }
        };
        card.setOpaque(false);
        card.setBorder(new EmptyBorder(16, 16, 16, 16));
        card.setAlignmentX(LEFT_ALIGNMENT);
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE));
        return card;
    }

    private JLabel fieldLabel(String text) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("Nexa Extra Light", Font.PLAIN, 12));
        l.setForeground(MUTED);
        return l;
    }

    private void showError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Error", JOptionPane.ERROR_MESSAGE);
    }

    // ── Inner: styled text field ──────────────────────────────────────────────
    static class StyledField extends JTextField {
        private final String ph;
        private boolean active = false;

        StyledField(String placeholder) {
            ph = placeholder;
            super.setText(ph);
            setFont(new Font("Nexa Extra Light", Font.PLAIN, 13));
            setForeground(new Color(0x8B949E));
            setBackground(new Color(0x0D1117));
            setCaretColor(new Color(0x58A6FF));
            refreshBorder();
            setPreferredSize(new Dimension(200, 38));

            addFocusListener(new FocusAdapter() {
            });
        }

        private void refreshBorder() {
            Color c = active ? new Color(0x58A6FF) : new Color(0x30363D);
            setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(c, 1, true), new EmptyBorder(6, 10, 6, 10)));
        }

        @Override public String getText() {
            String t = super.getText();
            return t.equals(ph) ? "" : t;
        }
    }

    // ── Inner: styled combo for states ───────────────────────────────────────
    static class StyledCombo extends JComboBox<String> {
        private final String[] codes;
        StyledCombo(Map<String, String> states) {
            codes = states.keySet().toArray(new String[0]);
            for (Map.Entry<String, String> e : states.entrySet())
                addItem(e.getValue() + " (" + e.getKey() + ")");
            setFont(new Font("Nexa Extra Light", Font.PLAIN, 13));
            setBackground(new Color(0x0D1117));
            setForeground(new Color(0xE6EDF3));
            setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(0x30363D), 1, true),
                new EmptyBorder(4, 6, 4, 6)));
            setPreferredSize(new Dimension(220, 38));
        }
        String getSelectedCode() { return codes[getSelectedIndex()]; }
    }
}