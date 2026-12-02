package multithreading;

public class MyThreadNew extends Thread {
    MyThreadNew(String name){
        super(name);
        System.out.println("MyThreadNew constructor is called: " + Thread.currentThread().getName() + " " + Thread.currentThread().getPriority());
    }
    @Override
    public void run() {
        System.out.println("Thread is running: " + Thread.currentThread().getName() + " " + Thread.currentThread().getPriority());
        try{
            for(int i=0; i<5; i++){
                System.out.println("Thread is running: "+i +"  " + Thread.currentThread().getName() + " " + Thread.currentThread().getPriority());
                Thread.sleep(1000);
                Thread.yield();
            }
            // Thread.sleep(2000);
        }catch(InterruptedException e){
            System.out.println("Thread interrupted: " + Thread.currentThread().getName() + " " + Thread.currentThread().getPriority());
        }
    }
    public static void main(String[] args) throws InterruptedException {
        MyThreadNew t1 = new MyThreadNew("MyThreadNew Biswajit");
        MyThreadNew t2 = new MyThreadNew("MyThreadNew Palash");
        t1.setPriority(3);
        System.out.println(t1.getName() + " --> " + t1.getPriority() + " ==> " + t1.getState());

        t1.start();
        // t1.setDaemon(true);
        // t1.join();
        // t1.interrupt();
        t2.start();
        System.out.println(t1.getName() + " --> " + t1.getPriority() + " ==> " + t1.getState());
        // t2.start();
        System.out.println(t1.getName() + " --> " + t1.getState());
        System.out.println(Thread.currentThread().getName() +" ==> "+ Thread.currentThread().getState());
        
        // Thread.sleep(2000); // sleep for 1 second
        // System.out.println(t1.getName() + " --> " + t1.getState());
        // System.out.println(Thread.currentThread().getName() +" ==> "+ Thread.currentThread().getState());

        // // t1.join();
        // System.out.println(t1.getName() + " --> " + t1.getState());
        // System.out.println(Thread.currentThread().getName() +" ==> "+ Thread.currentThread().getState());



    }
}