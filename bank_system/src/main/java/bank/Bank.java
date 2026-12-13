package bank;

import java.util.HashMap;
import java.util.Map;


public class Bank {
    private Map<Integer, Account> accounts = new HashMap<>();

    public Account createAccount(int id, String name, long stbalance) {
        Account ac=new Account(id,name,stbalance);
        if (accounts.containsKey(ac.getID())){
            throw new IllegalArgumentException("Такой айди существует");
        }
        accounts.put(id,ac);
        return ac;
    }
    public void deposit(int id, long amount){
        if (!accounts.containsKey(id)){
            throw new IllegalArgumentException("Такой айди не существует");
        }
        accounts.get(id).deposit(amount);
    }
    public void withdraw(int id, long amount){
        if (!accounts.containsKey(id)){
            throw new IllegalArgumentException("Такой айди не существует");
        }
        accounts.get(id).withdraw(amount);
    }
}