import java.util.List;
import java.util.Map;
import javax.swing.SwingUtilities;

public class Main {

    static final Map<String, Integer> centers = Map.ofEntries(
            Map.entry("KER",42),
            Map.entry("TAM",17),
            Map.entry("PON",88),
            Map.entry("AND",5),
            Map.entry("TEL",23),
            Map.entry("ODI",61),
            Map.entry("CHA",34),
            Map.entry("JHA",79),
            Map.entry("WBE",12),
            Map.entry("SIK",95),
            Map.entry("BIH",50),
            Map.entry("UPA",8),
            Map.entry("UTT",73),
            Map.entry("HIM",29),
            Map.entry("LAD",64),
            Map.entry("JNK",19),
            Map.entry("PUN",82),
            Map.entry("CHG",37),
            Map.entry("HAR",55),
            Map.entry("DEL",91),
            Map.entry("RAJ",32),
            Map.entry("MPR",68),
            Map.entry("GUJ",14),
            Map.entry("DND",47),
            Map.entry("MAH",81),
            Map.entry("GOA",26),
            Map.entry("KAR",59),
            Map.entry("ASS",31),
            Map.entry("ARU",76),
            Map.entry("NAG",11),
            Map.entry("MAN",99),
            Map.entry("MIZ",2),
            Map.entry("TRI",6),
            Map.entry("MEG",52),
            Map.entry("LAK",87),
            Map.entry("ANI",21)
        );

        public static void main(String[] args) {

        List<Exam> examList = new java.util.ArrayList<>();
        examList.add(new Exam("Mathematics",   new Date(10, 6, 2026)));
        examList.add(new Exam("Theoretical Physics",        new Date(12, 6, 2026)));
        examList.add(new Exam("Professional Language",        new Date(15, 6, 2026)));
        examList.add(new Exam("Computer Science", new Date(18, 6, 2026)));



            SwingUtilities.invokeLater(() -> new ExamRegistrationGUI(examList));
        }
}