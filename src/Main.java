public class Main {
    public static void main(String[] args) {
        int Money = 15;
        int Price = 1;
        int WrapTrade = 3; //Количество обёрток за новую шоколадку
        int MaxChocolate = calcMaxCh(Money, Price, WrapTrade);
        System.out.println("Максимальное количество шоколадок: " + MaxChocolate);
    }

    public static int calcMaxCh(int Money, int Price, int WrapTrade) {
        int Chocolates = Money / Price;
        int Wrap = Chocolates;

        while (Wrap >= WrapTrade) {
            int NewChocolate = Wrap / WrapTrade;
            Chocolates += NewChocolate;
            Wrap = Wrap -(NewChocolate * WrapTrade) + NewChocolate;
        }
        return Chocolates;
    }
}