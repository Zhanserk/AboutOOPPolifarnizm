package PaymentProcceing;

public class CreditCard extends Payment{

    public CreditCard(double amount){
        super(amount);

    }



    @Override
    public void proccesPayment(){
        System.out.println("Оплату на карту на сумму " + amount + " все прошло у нас успешно");

    }

}
