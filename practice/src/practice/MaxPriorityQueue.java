package practice;

//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

public class MaxPriorityQueue {
    private Job[] arr = new Job[10];
    private int current = -1;

    MaxPriorityQueue() {
    }

    public int capacity() {
        return this.arr.length;
    }

    public int size() {
        return this.current + 1;
    }

    public boolean isEmpty() {
        return this.size() == 0;
    }

    public void insert(Job var1) {
        if (this.size() == this.capacity()) {
            Job[] var2 = new Job[this.capacity() * 2];

            for(int var3 = 0; var3 < this.size(); ++var3) {
                var2[var3] = this.arr[var3];
            }

            this.arr = var2;
        }

        this.arr[++this.current] = var1;
    }

    public Job extractMax() {
        Job var1 = this.getMax();
        this.removeAt(this.getIndex(var1));
        return var1;
    }

    public Job getMax() {
        if (this.isEmpty()) {
            throw new RuntimeException("Error: <priority queue empty>");
        } else {
            Job var1 = this.arr[0];

            for(int var2 = 1; var2 < this.size(); ++var2) {
                if (this.arr[var2].priority > var1.priority) {
                    var1 = this.arr[var2];
                }
            }

            return var1;
        }
    }

    private int getIndex(Job var1) {
        if (!this.contains(var1)) {
            throw new RuntimeException("Error: <" + var1.processID + " no such data in priority queue>");
        } else {
            for(int var2 = 0; var2 < this.size(); ++var2) {
                if (this.arr[var2] == var1) {
                    return var2;
                }
            }

            return -1;
        }
    }

    public boolean contains(Job var1) {
        if (this.isEmpty()) {
            throw new RuntimeException("Error: <empty priority queue>");
        } else {
            Job[] var2 = this.arr;
            int var3 = var2.length;

            for(int var4 = 0; var4 < var3; ++var4) {
                Job var5 = var2[var4];
                if (var5 == var1) {
                    return true;
                }
            }

            return false;
        }
    }

    public void removeAt(int var1) {
        if (this.isEmpty()) {
            throw new RuntimeException("Error: <empty priority queue>");
        } else {
            for(int var2 = var1; var2 < this.size(); ++var2) {
                if (var2 != this.size() - 1) {
                    this.arr[var2] = this.arr[var2 + 1];
                }
            }

            --this.current;
        }
    }

    public int getPriority(int var1) {
        if (var1 < this.size() && var1 >= 0) {
            return this.arr[var1].priority;
        } else {
            throw new RuntimeException("Error: <invalid index>");
        }
    }
}
