public class circularQUEUE {



    job[] queue;

        public int front;
        public int rear;
        public int count;
        public int capacity;

        // Constructor
        public circularQUEUE() {

            capacity = 4;
            queue = new job[capacity];

            front = 0;
            rear = -1;
            count = 0;
        }

        // Check if queue is empty
        public boolean isEmpty() {
            return count == 0;
        }

        // Check if queue is full
        public boolean isFull() {
            return count == capacity;
        }

        // Return queue size
        public int size() {
            return count;
        }

        // Add new print job
        public void enqueue(job job) {

            // Input validation
            if (job == null ||
                    job.jobID == null ||
                    job.jobID.trim().isEmpty() ||
                    job.studentName == null ||
                    job.studentName.trim().isEmpty() ||
                    job.documentName == null ||
                    job.documentName.trim().isEmpty() ||
                    job.pages <= 0) {

                System.out.println("Invalid input!");
                return;
            }

            // Check duplicate ID
            for (int i = 0; i < count; i++) {

                int index = (front + i) % capacity;

                if (queue[index].jobID.equalsIgnoreCase(job.jobID)) {
                    System.out.println("Duplicate Job ID!");
                    return;
                }
            }

            // Expand if full
            if (isFull()) {
                expandCapacity();
            }

            // Circular insertion
            rear = (rear + 1) % capacity;

            queue[rear] = job;

            count++;

            System.out.println("Job Added: " + job.jobID);
        }

        // Remove oldest job
        public job dequeue() {

            if (isEmpty()) {

                System.out.println("Queue is Empty!");
                return null;
            }

            job removed = queue[front];

            queue[front] = null;

            front = (front + 1) % capacity;

            count--;

            if (count == 0) {
                front = 0;
                rear = -1;
            }

            return removed;
        }

        // Display all jobs in FIFO order
        public void displayAll() {

            if (isEmpty()) {

                System.out.println("Queue is Empty!");
                return;
            }

            System.out.println("\n--- ALL PRINT JOBS ---");

            for (int i = 0; i < count; i++) {

                int index = (front + i) % capacity;

                queue[index].displayJob();

                System.out.println("--------------------");
            }
        }

        // Expand capacity and preserve FIFO
        public void expandCapacity() {

            int oldCapacity = capacity;

            int newCapacity = capacity * 2;

            job[] newQueue =
                    new job[newCapacity];

            for (int i = 0; i < count; i++) {

                int index = (front + i) % capacity;

                newQueue[i] = queue[index];
            }

            queue = newQueue;

            capacity = newCapacity;

            front = 0;

            rear = count - 1;

            System.out.println("Old Capacity: " + oldCapacity);
            System.out.println("New Capacity: " + capacity);
        }
    }

