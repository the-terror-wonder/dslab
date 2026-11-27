import java.util.Random;  
  
// Coordinator class controls access to the critical section (CS)  
class Coordinator {  
    private boolean isResourceFree = true;  
  
    // Request access to critical section  
    public synchronized boolean requestCS(int processId) {  
        if (isResourceFree) {  
            isResourceFree = false;  
            System.out.println("Coordinator: Granting access to Process " + processId);  
            return true;  
        } else {  
            System.out.println("Coordinator: Process " + processId + " must wait.");  
            return false;  
        }  
    }  
  
    // Release the critical section  
    public synchronized void releaseCS(int processId) {  
        isResourceFree = true;  
        System.out.println("Coordinator: Process " + processId + " released CS.");  
    }  
}  
  
// Process class representing individual nodes/threads  
class ProcessNode extends Thread {  
    private int processId;  
    private Coordinator coordinator;  
    private Random random = new Random();  
  
    public ProcessNode(int processId, Coordinator coordinator) {  
        this.processId = processId;  
        this.coordinator = coordinator;  
    }  
  
    @Override  
    public void run() {  
        try {  
            // Simulate random internal work before needing resource  
            Thread.sleep(random.nextInt(1000));  
              
            boolean granted = false;  
            while (!granted) {  
                // Request access from coordinator  
                granted = coordinator.requestCS(processId);  
                  
                if (!granted) {  
                    // Wait before retrying if access was denied  
                    Thread.sleep(1000);  
                }  
            }  
  
            // --- CRITICAL SECTION ---  
            System.out.println("--> Process " + processId + " IS INSIDE the Critical Section.");  
            Thread.sleep(1500); // Simulate work inside critical section  
            System.out.println("<-- Process " + processId + " LEAVING the Critical Section.");  
  
            // Release resource  
            coordinator.releaseCS(processId);  
  
        } catch (InterruptedException e) {  
            System.out.println("Process " + processId + " was interrupted.");  
        }  
    }  
}  
  
// Main Simulation Driver  
public class DistributedMutualExclusionSim {  
    public static void main(String[] args) {  
        Coordinator coordinator = new Coordinator();  
        int totalProcesses = 5;  
  
        ProcessNode[] processes = new ProcessNode[totalProcesses];  
  
        // Create and start multiple processes (threads)  
        for (int i = 0; i < totalProcesses; i++) {  
            processes[i] = new ProcessNode(i + 1, coordinator);  
            processes[i].start();  
        }  
  
        // Wait for all processes to finish  
        for (int i = 0; i < totalProcesses; i++) {  
            try {  
                processes[i].join();  
            } catch (InterruptedException e) {  
                e.printStackTrace();  
            }  
        }  
  
        System.out.println("Simulation complete: All processes finished execution.");  
    }  
}