package practice;

//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

public interface Schedulerr {
    void allocateCPU(Job var1);

    Job dequeue();

    void enqueue(Job var1);

    String getRemainingProcesses();

    boolean isEmpty();

    Node peek();
}
