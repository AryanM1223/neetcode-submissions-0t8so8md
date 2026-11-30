class MinStack {
    int[] arr;
    int[] minArr;
    int xpo = -1;

    public MinStack() {
        this.arr = new int[30000];
        this.minArr = new int[30000];
    }

    public void push(int val) {
        xpo++;
        arr[xpo] = val;
        minArr[xpo] = xpo == 0 ? val : Math.min(val, minArr[xpo - 1]);
    }

    public void pop() {
        xpo--;
    }

    public int top() {
        return arr[xpo];
    }

    public int getMin() {
        return minArr[xpo];
    }
}