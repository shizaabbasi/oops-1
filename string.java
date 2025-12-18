class string{
    public static void main(String[] args) {
        String first="cod";
        String second="ingal";
        String codingal=first+second;
        String codingalTrick="welcome"+"to"+"codingal";
        String codingalCapital=codingal.toUpperCase();
        String codingalSmall=codingalCapital.toLowerCase();
        int length_of_codingal=codingal.length();
        int length_of_codingal_trick=codingalTrick.length();
        int sum=length_of_codingal+length_of_codingal_trick;
        System.out.println(codingal);
        System.out.println(codingalTrick);
        System.out.println(codingalCapital);
        System.out.println(codingalSmall);
        System.out.println(sum);
    }
}