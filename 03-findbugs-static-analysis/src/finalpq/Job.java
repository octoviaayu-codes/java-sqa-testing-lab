package finalpq;

public class Job {
    public int priority;
    public int count;
    public String job;

    public Job() {
        this.priority = 0;
        this.count = 0;
        this.job = "";
    }

    public Job(int priority, int count, String job) {
        this.priority = priority;
        this.count = count;
        this.job = job;
    }
}


