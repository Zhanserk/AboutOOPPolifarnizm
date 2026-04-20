package PaymentProcceing;

public class QRPay extends Payment{

    public QRPay(double amount){
        super(amount);
    }



    @Override
    public void proccesPayment(){
        System.out.println("Оплату на QR " + amount + " все прошло у нас успешно");
    }
}
