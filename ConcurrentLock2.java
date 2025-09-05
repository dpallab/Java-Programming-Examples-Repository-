import java.util.concurrent.locks.Lock; //basically interface
import java.util.concurrent.locks.ReentrantLock;    //sub class
import java.util.concurrent.locks.ReadWriteLock; //basically interface
import java.util.concurrent.locks.ReentrantReadWriteLock;     //sub class

class Callme
{
    int count = 0;
    void increament()
    {
        try
        {
            count++;
            System.out.println(Thread.currentThread().getName() + " increasing count = " + count);
            Thread.sleep(2000);
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

}
class Caller implements Runnable
{

    Callme target;
    Thread t;
    Lock lock;

    public Caller(Callme targ, Lock lock)
    {
        target = targ;
        this.lock = lock;
        t = new Thread(this);
        t.start();
    }

    public void run()
    {
        try
        {
            lock.lock();
            System.out.println(Thread.currentThread().getName() + " Has Acquired lock ---->");
            target.increament();
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
        finally
        {
            System.out.println(Thread.currentThread().getName() + " Has released lock !!!!!");
            lock.unlock();
        }

        // synchronized (target) {
        // target.call(msg);
        // }

    }
}

class Lock11
{
    public static void main(String args[])
    {
        Callme target = new Callme();
        ReadWriteLock lock = new ReentrantReadWriteLock();

        Lock writelock = lock.writeLock();
        Lock readlock = lock.readLock();

        Caller ob1 = new Caller(target, writelock);
        Caller ob2 = new Caller(target, writelock);
        Caller ob3 = new Caller(target, readlock);
        Caller ob4 = new Caller(target, readlock);
        Caller ob5 = new Caller(target, readlock);
        // wait for threads to end
        try
        {
            ob1.t.join();
            ob2.t.join();
            ob3.t.join();
            ob4.t.join();
            ob5.t.join();
        }
        catch (InterruptedException e)
        {
            System.out.println("Interrupted");
        }
    }
}