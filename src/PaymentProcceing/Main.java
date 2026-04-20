package PaymentProcceing;

public class Main {
    public static void main(String[] args) {
        Checkout checkout = new Checkout();
        Payment payment = new Payment(7945);


        Payment card = new CreditCard(85000);
        Payment qr = new QRPay(811545);





        payment.proccesPayment();







        checkout.bill(card);
        checkout.bill(qr);
    }



}
