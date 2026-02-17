public class Main {

    public static void main(String[] args) {
/*
        // 1. Creare Echipe
        Team liverpool = new Team("Liverpool", "Anfield", 61000);
        Team realMadrid = new Team("Real Madrid", "Santiago Bernabeu", 85000);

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


        // =========================================================================
        // 4. Start Meci
        // =========================================================================

        System.out.println("Echipele au intrat pe teren!");
        System.out.println("Putere Liverpool: "+liverpool.calculateTeamStrength()+", putere Real Madrid: "+realMadrid.calculateTeamStrength());
        System.out.println("Capacitate Anfield: " + liverpool.getStadiumCapacity());
        System.out.println("--------------------------------------------------");

        Match match1 = new Match(liverpool, realMadrid);
        match1.startMatch();

 */
        new MatchGUI();
    }
}