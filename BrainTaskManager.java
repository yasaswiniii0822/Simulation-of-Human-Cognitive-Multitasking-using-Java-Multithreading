import java.util.*;
import java.util.concurrent.*;

public class BrainTaskManager {

    enum Mood { CALM, DISTRACTED, PEACEFUL }
    enum Emotion { CALM, SLIGHTLY_DISTRACTED, PEACEFUL }

    static class FocusManager {
        private Mood mood = Mood.CALM;
        private Emotion emotion = Emotion.CALM;
        private int energy = 85;

        void reduceEnergy(int amount) {
            energy -= amount;
            System.out.println("FocusManager: Energy dropped to " + energy + "%. Mood shifting.");
            mood = Mood.DISTRACTED;
            emotion = Emotion.SLIGHTLY_DISTRACTED;
        }

        void restore() {
            energy = 90;
            mood = Mood.CALM;
            emotion = Emotion.PEACEFUL;
            System.out.println("\nEmotion Update: Back to CALM. Energy at " + energy + "%.");
        }

        Mood getMood() { return mood; }
        int getEnergy() { return energy; }
    }

    static class BrainTask implements Runnable {
        private final String name;
        private boolean isPaused;
        private boolean isCompleted;
        private final int delay;

        BrainTask(String name, int delay) {
            this.name = name;
            this.delay = delay;
        }

        public String getName() { return name; }

        public void pause() {
            isPaused = true;
            System.out.println("[" + name + "] Paused by FocusManager.");
        }

        @Override
        public void run() {
            try {
                System.out.println("[" + name + "] Starting...");
                Thread.sleep(delay);

                if (isPaused) {
                    System.out.println("[" + name + "] Still paused. Skipping execution.");
                    return;
                }

                if (name.contains("Ice Cream")) {
                    System.out.println("[" + name + "] No ice cream found. Throwing DisappointmentException.");
                    System.out.println("    Handled: Playing sad music and moving on.");
                } else if (name.contains("Finish Java Assignment")) {
                    System.out.println("[" + name + "] Processing logic...");
                    System.out.println("[" + name + "] Task completed successfully.");
                    isCompleted = true;
                } else if (name.contains("Think About Life Choices")) {
                    System.out.println("[" + name + "] Running deep thoughts in background...");
                    Thread.sleep(1500);
                    System.out.println("[" + name + "] Went too deep. Interrupting.");
                } else if (name.contains("Move to the mountains")) {
                    System.out.println("[" + name + "] Occupying 40% of available focus.");
                }

            } catch (InterruptedException e) {
                System.out.println("[" + name + "] Thread interrupted.");
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("----------------------------------------------------");
        System.out.println("  Brain Task Manager - Starting Up");
        System.out.println("----------------------------------------------------");
        System.out.println("  Memory system initialized.");

        FocusManager fm = new FocusManager();
        System.out.println("  FocusManager ready. Mood: " + fm.getMood() + " | Energy: " + fm.getEnergy() + "%");
        System.out.println("----------------------------------------------------\n");

        List<BrainTask> tasks = new ArrayList<>(Arrays.asList(
            new BrainTask("Finish Java Assignment", 2000),
            new BrainTask("Scroll Instagram", 1000),
            new BrainTask("Crave Ice Cream", 1200),
            new BrainTask("Think About Life Choices", 1800)
        ));

        System.out.println("Running all active thoughts...");
        System.out.println("----------------------------------------------------");

        ExecutorService executor = Executors.newFixedThreadPool(3);
        for (BrainTask task : tasks)
            executor.submit(task);

        Thread.sleep(2000);
        fm.reduceEnergy(15);

        System.out.println("\nException: OverthinkingException");
        System.out.println("  Handled: Pausing non-essential threads.\n");

        tasks.get(1).pause();
        tasks.get(2).pause();

        System.out.println("  Saving paused thoughts to Short-Term Memory (ArrayList).");
        System.out.println("  Memory Status: 2 items stored.\n");

        System.out.println("  Entering short rest mode for 3 seconds...");
        Thread.sleep(3000);

        System.out.println("\nDream sequence initiated:");
        System.out.println("  - Submitting the assignment early.");
        System.out.println("  - Eating unlimited ice cream.");
        System.out.println("  - Java code compiles on the first try. (Unlikely.)");
        System.out.println("----------------------------------------------------");

        System.out.println("  Waking up...");
        fm.restore();

        BrainTask randomThought = new BrainTask("Move to the mountains", 1500);
        executor.submit(randomThought);
        Thread.sleep(1500);
        executor.shutdown();

        System.out.println("----------------------------------------------------");
        System.out.println("  Brain Activity Summary");
        System.out.println("  Completed  : Finish Java Assignment");
        System.out.println("  Paused     : Scroll Instagram");
        System.out.println("  Resolved   : Crave Ice Cream");
        System.out.println("  Interrupted: Think About Life Choices");
        System.out.println("  Lingering  : Move to the mountains (still running)");
        System.out.println("----------------------------------------------------");
        System.out.println("  Final Log: Multitasking complete. Mood: Peaceful. Focus restored.");
        System.out.println("----------------------------------------------------");
        System.out.println("  Program ended. No unhandled exceptions.");
    }
}