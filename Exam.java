public class Exam {

    private String subName;
    private Date examDate;

    public Exam(String subName, Date date) {
        this.subName = subName;
        this.examDate = date;
    }

    public Date getDate() {
        return this.examDate;
    }

    public String getName() {
        return this.subName;
    }

}
