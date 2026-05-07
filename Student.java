
import java.util.ArrayList;
import java.util.HashMap;

public class Student {

    String name;
    int age;
    String state;

    String allottedState = "None";
    int allottedSeat = -1;

    public ArrayList<Exam> exams = new ArrayList<>();

    HashMap<Date, String[]> sData = new HashMap<>();


    


    public Student(String name, int age, String state) {
        this.name = name;
        this.age = age;
        this.state = state;
    }

    public void studentJoins(Exam exam) {
        if(exams.contains(exam)) return;

        if(ExamCenter.isCenterFull(this.state, exam)) {

            String gottenState;

            for(int i=1; i<25; i++) {
                if(ExamCenter.priorityToState.containsKey(ExamCenter.statePriorities.get(this.state) + i)) {
                    gottenState = ExamCenter.priorityToState.get(
                    ExamCenter.statePriorities.get(this.state) + i);
                    if(!ExamCenter.isCenterFull(gottenState, exam)) {
                        ExamCenter.addStudent(this, exam, gottenState);
                        exams.add(exam);
                        break;
                    }
                }

                if(ExamCenter.priorityToState.containsKey(ExamCenter.statePriorities.get(this.state) - i)) {
                    gottenState = ExamCenter.priorityToState.get(
                    ExamCenter.statePriorities.get(this.state) - i);
                    if(!ExamCenter.isCenterFull(gottenState, exam)) {
                        ExamCenter.addStudent(this, exam, gottenState);
                        exams.add(exam);
                        break;
                    }
                }
            }


        } else {
            ExamCenter.addStudent(this, exam, this.state);
            exams.add(exam);
        }

    }

    public void allotStudent(String state, int seat, Date date){
        this.allottedSeat = seat;
        this.allottedState = state;

        String[] sd = {state, String.valueOf(seat)};

        sData.put(date, sd);
    }

    public String[] getStudentDetails() {

        return new String[]{this.name, String.valueOf(this.age), this.state, this.allottedState, String.valueOf(allottedSeat)};
    }

}
