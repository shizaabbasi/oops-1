class counter{
    int number=10;
    void increment(){
        number=number+1;
    }
    public static void main(String[] args) {
        counter obj1=new counter();
        obj1.increment();
        System.out.println(obj1.number);
    }
}
