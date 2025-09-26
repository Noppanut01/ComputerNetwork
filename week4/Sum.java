public class Sum {
    int from;
    int where;
    long result = 0;

    public Sum(int from, int where) {
        this.from = from;
        this.where = where;
    }

    public void run() {
        for (int i = from; i <= where; i++) {
            result += i;
        }
    }

    public long getResult() {
        return result;
    }

    public static void main(String[] args) {
        Sum s = new Sum(0, 1000000);
        s.run();
        System.out.println("Result " + s.getResult());
    }
}
