public class remaining_pens {
    public static void main (String[] args){
        int totalpens = 14;
        int students =3;
        int pens_per_student = totalpens / students ;
        int remaining_pens = totalpens % students ;
        System.out.println(
                           "\nPens per student = " + pens_per_student +
                           "\nRemaining pens = " + remaining_pens);




    }
}
