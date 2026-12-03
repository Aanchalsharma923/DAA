
import java.util.Arrays;

public class JobSequencing {

    // CLASS TO STORE JOB DETAILS
    static class Job {

        char id;
        int deadline;
        int profit;

        // Constructor to initialize job details.
        Job(char id, int deadline, int profit) {

            this.id = id;
            this.deadline = deadline;
            this.profit = profit;
        }
    }


    // MAIN METHOD
    public static void main(String[] args) {

        // Create jobs with their IDs, deadlines and profits.
        Job[] jobs = {
            new Job('A', 2, 100),
            new Job('B', 1, 19),
            new Job('C', 2, 27),
            new Job('D', 1, 25),
            new Job('E', 3, 15)
        };


        // STEP 1: SORT JOBS BY PROFIT IN DESCENDING ORDER.

        // Jobs with higher profit are considered first.
        Arrays.sort(jobs, (a, b) ->
                b.profit - a.profit
        );


        // STEP 2: FIND THE MAXIMUM DEADLINE.

        int maxDeadline = 0;

        for (Job job : jobs) {

            maxDeadline = Math.max(
                    maxDeadline,
                    job.deadline
            );
        }


        // STEP 3: CREATE TIME SLOTS.

        // Each slot can contain only one job.
        // Initially, all slots are empty.
        char[] slots = new char[maxDeadline + 1];

        boolean[] filled = new boolean[maxDeadline + 1];


        // Variable to store total profit.
        int totalProfit = 0;

        // Count of successfully scheduled jobs.
        int jobCount = 0;


        // STEP 4: SCHEDULE EACH JOB.

        for (Job job : jobs) {

            // Start checking from the job's deadline.
            // We want to place the job as late as possible.
            for (int j = job.deadline; j >= 1; j--) {

                // Check whether this time slot is empty.
                if (!filled[j]) {

                    // Schedule the job in this slot.
                    slots[j] = job.id;

                    // Mark the slot as occupied.
                    filled[j] = true;

                    // Add the job's profit.
                    totalProfit += job.profit;

                    // Increase scheduled job count.
                    jobCount++;

                    // Job has been scheduled.
                    // Move to the next job.
                    break;
                }
            }
        }


        // STEP 5: DISPLAY SCHEDULED JOBS.

        System.out.println("JOB SEQUENCING RESULTS");
        System.out.println("----------------------");

        System.out.println("Scheduled Jobs:");

        for (int i = 1; i <= maxDeadline; i++) {

            // Display only occupied slots.
            if (filled[i]) {

                System.out.println(
                        "Time Slot " + i + ": Job " + slots[i]
                );
            }
        }


        // DISPLAY FINAL RESULTS.

        System.out.println("\nTotal Jobs Scheduled: " + jobCount);

        System.out.println("Maximum Profit: " + totalProfit);
    }
}


/*
TIME AND SPACE COMPLEXITY:

1. TIME COMPLEXITY: O(n log n + n * D)

   - Sorting jobs takes O(n log n).
   - Finding maximum deadline takes O(n).
   - Scheduling each job may check up to D slots.
   - Therefore, scheduling takes O(n * D).

   Here:
   n = Number of jobs.
   D = Maximum deadline.

2. SPACE COMPLEXITY: O(n + D)

   - Job array requires O(n) space.
   - Slot array requires O(D) space.
   - Filled array requires O(D) space.

CONCLUSION:

The Greedy algorithm selects jobs with higher profit
first and schedules them in the latest available slot
before their deadlines to maximize total profit.
*/




import java.util.Arrays;

public class JobSequencing {

    static class Job {
        char id;
        int deadline;
        int profit;

        Job(char id, int deadline, int profit) {
            this.id = id;
            this.deadline = deadline;
            this.profit = profit;
        }
    }

    public static void main(String[] args) {

        Job[] jobs = {
            new Job('A', 2, 100),
            new Job('B', 1, 19),
            new Job('C', 2, 27),
            new Job('D', 1, 25),
            new Job('E', 3, 15)
        };

        int n = jobs.length;

        // STEP 1: SORT JOBS BY PROFIT (DESCENDING)

        for (int i = 0; i < n - 1; i++) {

            for (int j = 0; j < n - i - 1; j++) {

                if (jobs[j].profit < jobs[j + 1].profit) {

                    Job temp = jobs[j];
                    jobs[j] = jobs[j + 1];
                    jobs[j + 1] = temp;
                }
            }
        }

        // STEP 2: FIND MAXIMUM DEADLINE

        int maxDeadline = 0;

        for (int i = 0; i < n; i++) {

            if (jobs[i].deadline > maxDeadline) {
                maxDeadline = jobs[i].deadline;
            }
        }

        // STEP 3: CREATE TIME SLOTS

        char[] slots = new char[maxDeadline + 1];

        boolean[] filled = new boolean[maxDeadline + 1];

        int totalProfit = 0;
        int jobCount = 0;

        // STEP 4: SCHEDULE JOBS

        for (int i = 0; i < n; i++) {

            // Start from the job's deadline
            for (int j = jobs[i].deadline; j >= 1; j--) {

                // Check whether slot is empty
                if (filled[j] == false) {

                    slots[j] = jobs[i].id;

                    filled[j] = true;

                    totalProfit = totalProfit + jobs[i].profit;

                    jobCount++;

                    break;
                }
            }
        }

        // STEP 5: DISPLAY RESULTS

        System.out.println("Scheduled Jobs:");

        for (int i = 1; i <= maxDeadline; i++) {

            if (filled[i] == true) {

                System.out.println("Slot " + i + ": Job " + slots[i]);
            }
        }

        System.out.println("Total Jobs: " + jobCount);

        System.out.println("Maximum Profit: " + totalProfit);
    }
}

/*
TIME COMPLEXITY:

Sorting: O(n²) using Bubble Sort
Finding deadline: O(n)
Scheduling: O(n * D)

Overall: O(n² + nD)

SPACE COMPLEXITY: O(n + D)

n = Number of jobs
D = Maximum deadline
*/

