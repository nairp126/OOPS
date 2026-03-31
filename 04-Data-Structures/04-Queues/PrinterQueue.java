// PrinterQueue.java — 04-Data-Structures/04-Queues
// Concept: Queue as a real-world FIFO task scheduler
// Module: 04-Data-Structures
//
// A queue processes items in First-In-First-Out (FIFO) order — exactly
// like a print queue: the first document submitted is the first printed.
// This is the opposite of a stack (LIFO).

import java.util.ArrayDeque;
import java.util.Queue;

public class PrinterQueue {

    // Represents a print job
    static class PrintJob {
        private final String document;
        private final int pages;

        PrintJob(String document, int pages) {
            this.document = document;
            this.pages = pages;
        }

        @Override
        public String toString() {
            return "\"" + document + "\" (" + pages + " pages)";
        }
    }

    // Simulates a printer that processes one job at a time
    static class Printer {
        private final Queue<PrintJob> queue = new ArrayDeque<>();
        private int totalPrinted = 0;

        // Add a job to the back of the queue
        public void submit(PrintJob job) {
            queue.offer(job);  // offer = enqueue (returns false if full, unlike add which throws)
            System.out.println("  Queued: " + job);
        }

        // Process all jobs in FIFO order
        public void processAll() {
            System.out.println("\nPrinting...");
            while (!queue.isEmpty()) {
                PrintJob job = queue.poll();  // poll = dequeue (returns null if empty)
                System.out.println("  Printing: " + job);
                totalPrinted += job.pages;
            }
            System.out.println("Done. Total pages printed: " + totalPrinted);
        }

        // Peek at the next job without removing it
        public void showNext() {
            PrintJob next = queue.peek();  // peek = look without removing
            if (next != null) {
                System.out.println("  Next in queue: " + next);
            } else {
                System.out.println("  Queue is empty");
            }
        }
    }

    public static void main(String[] args) {
        Printer printer = new Printer();

        System.out.println("Submitting print jobs:");
        printer.submit(new PrintJob("Report Q4",    12));
        printer.submit(new PrintJob("Invoice #101",  2));
        printer.submit(new PrintJob("Presentation", 30));
        printer.submit(new PrintJob("Cover Letter",  1));

        printer.showNext();   // should show "Report Q4" — it was first in
        printer.processAll(); // processes in FIFO order
        printer.showNext();   // queue is now empty
    }
}
