class Customer {

    int amount = 1000;

    synchronized void withdraw(int amount) {

        System.out.println("Going to money withdraw");

        if(this.amount < amount) {

            System.out.println("Less balance : waiting for deposit...");

            try {

                wait();
            }

            catch(Exception e) {
            }
        }

        this.amount -= amount;

        System.out.println("Withdraw completed");
    }

    synchronized void deposit(int amount) {

        System.out.println("Going to deposit");

        this.amount += amount;

        System.out.println("Deposit completed");

        notifyAll();
    }
}

class InterThreadCommunication {

    public static void main(String args[]) {

        Customer c = new Customer();

        new Thread() {

            public void run() {

                c.withdraw(5000);
            }

        }.start();

        new Thread() {

            public void run() {

                c.deposit(10000);
            }

        }.start();
    }
}