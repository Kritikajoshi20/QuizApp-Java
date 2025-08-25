package quizapp;

public class TimerThread extends Thread {
    private int timeLimit;
    private boolean timeUp;

    public TimerThread(int timeLimit) {
        this.timeLimit = timeLimit;
        this.timeUp = false;
    }

    @Override
    public void run() {
        try {
            Thread.sleep(timeLimit * 1000);
            timeUp = true;
            System.out.println("\n⏰ Time's up!");
        } catch (InterruptedException e) {
            // timer stopped manually
        }
    }

    public boolean isTimeUp() {
        return timeUp;
    }
}
