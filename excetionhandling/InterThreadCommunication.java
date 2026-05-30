class Customer {

    int amount = 1000;

    synchronized void withdraw(int amount) {

        System.out.println(Thread.currentThread().getName() + " going to withdraw");

        if(this.amount < amount) {

            System.out.println("Less balance : waiting for deposit...");

            try {

                wait();
            }

            catch(Exception e) {
            }
        }

        this.amount -= amount;

        System.out.println(Thread.currentThread().getName() + " withdraw completed");
        System.out.println("Remaining balance : " + this.amount);
    }

    synchronized void deposit(int amount) {

        System.out.println(Thread.currentThread().getName() + " going to deposit");

        this.amount += amount;

        System.out.println("Deposit completed");
        System.out.println("Current balance : " + this.amount);

        notify();

        notifyAll();
    }
}

class InterThreadCommunication {

    public static void main(String args[]) {

        Customer c = new Customer();

        Thread t1 = new Thread() {

            public void run() {

                c.withdraw(5000);
            }
        };

        Thread t2 = new Thread() {

            public void run() {

                c.withdraw(4000);
            }
        };

        Thread t3 = new Thread() {

            public void run() {

                c.deposit(10000);
            }
        };

        t1.start();
        t2.start();
        t3.start();
    }
} 
