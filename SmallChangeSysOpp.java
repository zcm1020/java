package SmallChange.OPP;
/**
 * 该类完成零钱通项目的主要功能
 */

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class SmallChangeSysOpp {
    boolean loop = true;
    String key = "";
    Scanner scanner = new Scanner(System.in);
    String details = "----------------零钱通明细----------------";
    double money = 0;
    double balance = 0;
    Date date = null;
    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
    String note = "";
    public void mainMenu(){
        do{
            System.out.println("\n----------------零钱通菜单(OOP)----------------");
            System.out.println("\t\t\t1 零钱通明细");
            System.out.println("\t\t\t2 收益入账");
            System.out.println("\t\t\t3 消费");
            System.out.println("\t\t\t4 退出");
            System.out.println("请选择功能(1-4):");
            key = scanner.next();
            switch (key){
                case "1":
                    this.details();
                    break;
                case "2":
                    this.income();
                    break;
                case "3":
                    this.pay();
                    break;
                case "4":
                    this.exit();
                    break;
                default:
                    System.out.println("你选择的有误，请重新选择");
            }
        }while(loop);
    }
    public void details(){
        System.out.println(details);
    }
    public void income(){
        System.out.println("请输入收益入账金额:");
        money = scanner.nextDouble();
        balance += money;
        if(money <= 0){
            System.out.println("收益入账金额应该 大于 0");
            return;
        }
        date = new Date();
        details += "\n收益入账\t+" + money + "\t" + simpleDateFormat.format(date) +
                "\t余额\t" + balance;
    }
    public void pay(){
        System.out.println("请输入消费金额:");
        money = scanner.nextDouble();
        System.out.println("请输入消费店铺");
        note = scanner.next();
        //过关斩将的校验
        if(money <= 0 || money > balance){
            System.out.println("消费金额不正确");
            return;
        }
        balance -= money;
        date = new Date();
        details += "\n" + note + "\t-" + money + "\t" + simpleDateFormat.format(date) +
                "\t余额\t" + balance;
    }
    public void exit(){
        String choice = "";
        while(true){
            System.out.println("您是否要退出?y/n");
            choice = scanner.next();
            if("y".equals(choice) || "n".equals(choice)){
                break;
            }
        }
        if(choice.equals("y")){
            loop = false;
        }
    }
}
