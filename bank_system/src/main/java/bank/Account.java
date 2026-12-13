package bank;

public class Account {
    private int id;
    private String name;
    private long balance;

    public Account(int id,String name,long balance){
        if (balance<0){
            throw new IllegalArgumentException("Баланс не может быть отрицательным");
        }
        if (id<0){
            throw new IllegalArgumentException("ID не может быть отрицательным");
        }
        if (name==null || name.isBlank()){
            throw new IllegalArgumentException("Имя не может быть пустым");
        }
        this.id=id;
        this.name=name;
        this.balance=balance;
    }
    public int getID(){
        return id;
    }
    public String getName(){
        return name;
    }
    public long getBalance(){
        return balance;
    }
    public void deposit(long amount){
        if (amount<=0){
            throw new IllegalArgumentException("Сумма не может быть отрицательным");
        }
        balance=Math.addExact(balance, amount);;
    }
    public void withdraw(long amount){
        if (amount<=0){
            throw new IllegalArgumentException("Сумма не может быть отрицательным");
        }

        if (balance<amount){
            throw new IllegalArgumentException("Недостаточно средств");
        }
        balance-=amount;
    }
}