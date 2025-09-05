import java.util.concurrent.locks.Lock; //basically interface
import java.util.concurrent.locks.ReentrantLock;
class Callme {
  void call(String msg) {

    try {
      System.out.print("[");
      Thread.sleep(2000);

      System.out.print(msg);
      Thread.sleep(2000);

      System.out.println("]");
      // Thread.sleep(2000);
    } catch (InterruptedException e) {
      System.out.println("Interrupted");
    }

  }
}

class Caller implements Runnable {
  String msg;
  Callme target;
  Thread t;
  Lock lock ;

  public Caller(Callme targ, String s , Lock lock ) {
    target = targ;
    this.lock = lock ;
    msg = s;
    t = new Thread(this);
    t.start();

  }

  public void run() {

    try {
      lock.lock();
      target.call(msg);
      
    } catch (Exception e) {
      e.printStackTrace();
    }
    finally{
      lock.unlock();
    }
    
      // synchronized (target) {
     // target.call(msg);
    //}

  }
}

class synch {
  public static void main(String args[]) {
    Callme target = new Callme();
    Lock lock = new ReentrantLock() ; 


    Caller ob1 = new Caller(target, "Hello" ,lock );
    Caller ob2 = new Caller(target, "Synchronized" , lock );
    Caller ob3 = new Caller(target, "World" , lock );
    // wait for threads to end
    try {

      ob1.t.join();
      ob2.t.join();
      ob3.t.join();
      
    } catch (InterruptedException e) {

      System.out.println("Interrupted");

    }
  }
}