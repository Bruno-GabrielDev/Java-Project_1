package ExUserAcc;
import java.time.LocalDate;

public class Post {
    private final String quote;
    private final LocalDate date;
    private int claps;
    private int boos;
    private final UserAccount account;

    public Post(UserAccount account, String quote) {
        this.account = account;
        this.quote = quote;
        this.date = LocalDate.now();
        this.claps = 0;
        this.boos = 0;
    }

    public String show() {
        return "[" + date + "] " + account.getUserName() +
                " says \"" + quote + "\" | Claps: " + claps +
                " | Boos: " + boos;
    }

    public void clap() {
        claps++;
    }

    public void boo() {
        boos++;
    }

    public String getQuote() {
        return quote;
    }

    public LocalDate getDate() {
        return date;
    }

    public int getClaps() {
        return claps;
    }

    public int getBoos() {
        return boos;
    }

    public UserAccount getAccount() {
        return account;
    }
}