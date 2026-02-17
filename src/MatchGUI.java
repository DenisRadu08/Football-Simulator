import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;

public class MatchGUI extends JFrame {
    private JLabel lblScore;
    private JTextArea txtGameLog;
    private JButton btnStart;
    private JProgressBar progressBar;

    // variabile pentru starea meciului
    private Match currentMatch;
    private int currentMinute=0;
    private Timer matchTimer;

    private Team liverpool;
    private Team realMadrid;

    public MatchGUI() {
        setTitle("Football Simulator");
        setSize(1200,800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout()); //imparte fereastra in 5 zone, nord, sud, centru, etc

        // SCORUL
        lblScore = new JLabel("0 - 0", SwingConstants.CENTER);
        lblScore.setHorizontalAlignment(JLabel.CENTER);
        lblScore.setFont(new Font("Arial", Font.BOLD, 30));

        // PROGRESS BAR
        progressBar = new JProgressBar(0, 90);
        progressBar.setValue(0);
        progressBar.setStringPainted(true);

        // PANEL NORD
        JPanel panelNord = new JPanel(new GridLayout(2, 1)); //2 randuri, o coloana
        panelNord.add(lblScore);
        panelNord.add(progressBar);
        add(panelNord, BorderLayout.NORTH);

        // LOGUL
        txtGameLog = new JTextArea();
        txtGameLog.setEditable(false); // sa nu poata scrie utilizatorul in el
        txtGameLog.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(txtGameLog);
        add(scrollPane, BorderLayout.CENTER);

        // BUTONUL
        btnStart = new JButton("Start meci!");
        btnStart.setFont(new Font("Arial", Font.BOLD, 14));
        add(btnStart, BorderLayout.SOUTH);

        // ACTIUNEA BUTONULUI
        btnStart.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                startNewMatch();
            }
        });

        setVisible(true);
    }

    public HashMap<String,Integer> getMatchReport(Match match) {
        return match.getMatchReport();
    }

    public HashMap<String,Integer> getGoalReport(Match match) {
        return match.getGoalReport();
    }

    private void setupTeams()
    {
        liverpool = new Team("Liverpool", "Anfield", 61000);
        realMadrid = new Team("Real Madrid", "Santiago Bernabeu", 85000);

        // =========================================================================
        // 2. LIVERPOOL SQUAD (11 Titulari)
        // =========================================================================

        // Portar
        liverpool.addPlayer(new Goalkeeper("Alisson Becker", 89, Position.GOALKEEPER,90, 85, 88, 89, 91));

        // Fundași
        liverpool.addPlayer(new FieldPlayer("T. Alexander-Arnold", 86, Position.DEFENDER, 76, 80, 91, 78, 70, 72));
        liverpool.addPlayer(new FieldPlayer("Virgil van Dijk", 89, Position.DEFENDER, 78, 60, 75, 70, 91, 86));
        liverpool.addPlayer(new FieldPlayer("Ibrahima Konate", 83, Position.DEFENDER, 80, 45, 65, 60, 84, 88));
        liverpool.addPlayer(new FieldPlayer("Andy Robertson", 85, Position.DEFENDER, 82, 65, 80, 78, 81, 75));

        // Mijlocași
        liverpool.addPlayer(new FieldPlayer("Alexis Mac Allister", 84, Position.MIDFIELDER, 75, 80, 86, 84, 70, 75));
        liverpool.addPlayer(new FieldPlayer("Dominik Szoboszlai", 82, Position.MIDFIELDER, 84, 85, 82, 80, 60, 75));
        liverpool.addPlayer(new FieldPlayer("Ryan Gravenberch", 80, Position.MIDFIELDER, 80, 70, 82, 84, 70, 76));

        // Atacanți
        liverpool.addPlayer(new FieldPlayer("Mohamed Salah", 89, Position.ATTACKER, 89, 87, 82, 88, 45, 75));
        liverpool.addPlayer(new FieldPlayer("Luis Diaz", 84, Position.ATTACKER, 90, 78, 75, 88, 40, 70));
        liverpool.addPlayer(new FieldPlayer("Darwin Nunez", 82, Position.ATTACKER, 88, 80, 70, 75, 45, 86));


        // =========================================================================
        // 3. REAL MADRID SQUAD (11 Titulari)
        // =========================================================================

        // Portar
        realMadrid.addPlayer(new Goalkeeper("Thibaut Courtois", 90, Position.GOALKEEPER, 88, 80, 92, 86, 90));

        // Fundași
        realMadrid.addPlayer(new FieldPlayer("Dani Carvajal", 85, Position.DEFENDER, 80, 65, 80, 78, 84, 82));
        realMadrid.addPlayer(new FieldPlayer("Antonio Rudiger", 87, Position.DEFENDER, 88, 50, 65, 60, 88, 90));
        realMadrid.addPlayer(new FieldPlayer("Eder Militao", 85, Position.DEFENDER, 85, 60, 75, 70, 86, 84));
        realMadrid.addPlayer(new FieldPlayer("Ferland Mendy", 83, Position.DEFENDER, 90, 60, 70, 75, 82, 85));

        // Mijlocași
        realMadrid.addPlayer(new FieldPlayer("Fede Valverde", 88, Position.MIDFIELDER, 89, 82, 85, 84, 80, 85));
        realMadrid.addPlayer(new FieldPlayer("Jude Bellingham", 90, Position.MIDFIELDER, 82, 88, 87, 89, 78, 85));
        realMadrid.addPlayer(new FieldPlayer("A. Tchouameni", 84, Position.MIDFIELDER, 78, 70, 82, 75, 85, 86));

        // Atacanți
        realMadrid.addPlayer(new FieldPlayer("Vinicius Jr", 90, Position.ATTACKER, 95, 85, 82, 94, 40, 70));
        realMadrid.addPlayer(new FieldPlayer("Kylian Mbappe", 91, Position.ATTACKER, 97, 89, 80, 92, 40, 76));
        realMadrid.addPlayer(new FieldPlayer("Rodrygo", 86, Position.ATTACKER, 88, 82, 80, 87, 45, 65));
    }

    private void startNewMatch() {
        txtGameLog.setText("");
        currentMinute=0;
        lblScore.setText("0 - 0");
        btnStart.setEnabled(false); // dezactivam butonul cat timp se joaca

        setupTeams();
        lblScore.setText(liverpool.getName()+ "     0 - 0     "+realMadrid.getName());

        currentMatch=new Match(liverpool, realMadrid, txtGameLog);
        currentMatch.playMinute(0);

        matchTimer = new Timer(100, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                simulationLoop();
            }
        });
        matchTimer.start();
    }

    private void simulationLoop() {
        currentMinute++;
        progressBar.setValue(currentMinute);
        progressBar.setString("Minutul "+currentMinute);

        currentMatch.playMinute(currentMinute);

        lblScore.setText(liverpool.getName()+"     "+currentMatch.getHomeGoals()+" - "+ currentMatch.getAwayGoals()+"     "+realMadrid.getName());

        if(currentMinute >=90) {
            matchTimer.stop();
            btnStart.setEnabled(true); // reactivam butonul
            txtGameLog.append("\nFLUIER FINAL\n");
            txtGameLog.append("\n==================================\n");
            txtGameLog.append("          RAPORT FINAL            \n");
            txtGameLog.append("==================================\n");
            txtGameLog.append("Scor Final: " + lblScore.getText() + "\n\n");

            HashMap<String, Integer> stats=getMatchReport(currentMatch);
            int ocaziiHome = stats.getOrDefault("Ocazii "+ liverpool.getName(), 0);
            int suturiHome = stats.getOrDefault("Suturi " + liverpool.getName(), 0);
            int ocaziiAway = stats.getOrDefault("Ocazii " + realMadrid.getName(), 0);
            int suturiAway = stats.getOrDefault("Suturi " + realMadrid.getName(), 0);

            txtGameLog.append(">> "+ liverpool.getName()+":\n");
            txtGameLog.append("   - Ocazii create: " + ocaziiHome + "\n");
            txtGameLog.append("   - Suturi pe poarta: " + suturiHome + "\n\n");

            txtGameLog.append(">> " + realMadrid.getName() + ":\n");
            txtGameLog.append("   - Ocazii create: " + ocaziiAway + "\n");
            txtGameLog.append("   - Suturi pe poarta: " + suturiAway + "\n\n");

            txtGameLog.append("=== LISTA MARCATORI ===\n");
            HashMap<String, Integer> scorers = getGoalReport(currentMatch);

            if (scorers.isEmpty()) {
                txtGameLog.append("(Niciun gol marcat)\n");
            } else {
                scorers.forEach((k,v)->{txtGameLog.append(k+": "+v+"\n");});
            }
            txtGameLog.append("==================================\n");
        }
    }
}
