package model;

public class Account{
    private int number;
    private String holder;
    private double balance;


    public Account(int number, String holder, double balance){
        if(holder == null || holder.trim().isEmpty()){
            throw new IllegalArgumentException(" O campo não deve estar vazio");
        }
        this.number = number;
        this.holder = holder;
        this.balance = balance;
    }

    public Account(int number, String holder){
        this.number = number;
        this.holder = holder;
    }

    //SET/GET NUMBER
    public void setNumber(int number){
        this.number = number;
    }
    public int getNumber(){
        return number;
    }

    //SET/GET HOLDER
    public void setHolder(String holder){
        this.holder = holder;
    }
    public String getHolder(){
        return holder;
    }

    //SET/GET BALANCE
    public double getBalance(){
    return balance;
    }


    public void depositValue(double amount){
        balance += amount;
    }

    public void windraw(double amount){
        balance -= amount;
    }

    public String toString(){
        return "Account: "
                + number
                +" Client: "
                + holder
                +" Balance: "
                + balance;
    }

}