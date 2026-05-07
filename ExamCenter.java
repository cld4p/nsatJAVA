
import java.util.Map;
import static java.util.Map.entry;
import java.util.stream.Collectors;

public class ExamCenter {
    public static final Map<String, Integer> statePriorities = Map.ofEntries(
                entry("KER", 1),
                entry("TAM", 2),
                entry("PON", 3),
                entry("AND", 4),
                entry("TEL", 5),
                entry("ODI", 6),
                entry("CHA", 7),
                entry("JHA", 8),
                entry("WBE", 9),
                entry("SIK", 10),
                entry("BIH", 11),
                entry("UPA", 12),
                entry("UTT", 13),
                entry("HIM", 14),
                entry("LAD", 15),
                entry("JNK", 16),
                entry("PUN", 17),
                entry("CHG", 18),
                entry("HAR", 19),
                entry("DEL", 20),
                entry("RAJ", 21),
                entry("MPR", 22),
                entry("GUJ", 23),
                entry("DND", 24),
                entry("MAH", 25),
                entry("GOA", 26),
                entry("KAR", 27),
                entry("ASS", 28),
                entry("ARU", 29),
                entry("NAG", 30),
                entry("MAN", 31),
                entry("MIZ", 32),
                entry("TRI", 33),
                entry("MEG", 34),
                entry("LAK", 35),
                entry("ANI", 36)
        );

    public static final Map<Integer, String> priorityToState = statePriorities.entrySet()
    .stream()
    .collect(Collectors.toMap(Map.Entry::getValue, Map.Entry::getKey));

    public static boolean isCenterFull(String state, Exam exam) {
        Date d = exam.getDate();
        int currentOcc = FileManager.getLatestOcc(state, d);

        return currentOcc >= Main.centers.get(state);
    }

    public static void addStudent(Student s, Exam exam, String state) {
        Date d = exam.getDate();
        int currentOcc = FileManager.getLatestOcc(state, d);
        int nextSeat = currentOcc + 1;

        String fName = state+"-"+d.showDate();

        s.allotStudent(state, nextSeat, exam.getDate());
        if(currentOcc == 0) {
            FileManager.createExamCDate(fName, s);
        } else {
            FileManager.addToExamCDate(fName, s);
        }
    }

}
