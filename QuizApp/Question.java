import java.io.Serializable;

public class Question implements Serializable {
    private static final long serialVersionUID = 1L;
    public String question;
    public String A, B, C, D;
    public char correct; // A/B/C/D

    public Question(String q, String a, String b, String c, String d, char corr) {
        this.question = q;
        this.A = a;
        this.B = b;
        this.C = c;
        this.D = d;
        this.correct = Character.toUpperCase(corr);
    }

    @Override
    public String toString() {
        return question;
    }
}
