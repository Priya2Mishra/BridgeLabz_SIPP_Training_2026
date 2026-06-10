public class calc_discount {
    public static void main(String[] args){
        double fee = 125000;
        double discountPercent = 10 ;
        double discount = (fee * discountPercent) / 100 ;
        double discountedFee = fee - discount ;
        System.out.println ("discount amount = INR " + discount +
                            "\ndiscounted fee = INR " + discountedFee);



    }
}
