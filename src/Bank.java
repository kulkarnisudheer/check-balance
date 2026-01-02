
import java.util.Arrays;
import java.util.Scanner;

public class Bank {
String name;
long accountno;
String password;
 double balance;

public void values(String name,long accountno,String password,double balance){
    this.name = name;
    this.accountno = accountno;
    this.password = password;
    this.balance = balance;
    System.out.println(name);
    System.out.println(accountno);
    System.out.println(password);
    System.out.println(balance);
}

public double addamount(double balance){
   this.balance += balance;
    return this.balance;
}

public double withdraw(double deduct){
     this.balance -= deduct;
     return this.balance;
}

public static double balanceenquiry(Bank acc){

    return acc.balance;
}
}
class BankAccount{
    public static void main(String[] args) {
        Bank b = new Bank();
        b.values("sudheer",1234567l,"sudheer@123",1000);
        System.out.println(b.addamount(100));
        System.out.println(b.withdraw(100));
//        Bank.balanceenquiry(b);

    }
}
