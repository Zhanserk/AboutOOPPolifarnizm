package Game;

public class Surgeon extends Doctor{
    public void operate(){
        System.out.println("Хируг он готовится сделать им операцию");
    }

    @Override
    public void heal(){
        System.out.println("Этот хируг тоже очень хорошо леачать своих пациентов");
    }
}
