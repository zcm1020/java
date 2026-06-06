package SmallChange;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class SmallChangeSys {
    public static void main(String[] args) {
        boolean loop = true;
        String key = "";
        Scanner scanner = new Scanner(System.in);
        String details = "----------------零钱通明细----------------";
        double money = 0;
        double balance = 0;
        Date date = null;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        String note = "";
//        String choice = "";
        do{
            System.out.println("\n----------------零钱通菜单----------------");
            System.out.println("\t\t\t1 零钱通明细");
            System.out.println("\t\t\t2 收益入账");
            System.out.println("\t\t\t3 消费");
            System.out.println("\t\t\t4 退出");
            System.out.println("请选择功能(1-4):");
            key = scanner.next();
            switch (key){
                case "1":
                    System.out.println(details);
                    break;
                case "2":
                    System.out.println("请输入收益入账金额:");
                    money = scanner.nextDouble();
                    balance += money;
                    if(money <= 0){
                        System.out.println("收益入账金额应该 大于 0");
                        break;
                    }
                    date = new Date();
                    details += "\n收益入账\t+" + money + "\t" + simpleDateFormat.format(date) +
                            "\t余额\t" + balance;
//                    System.out.println(details);
                    break;
                case "3":
                    System.out.println("请输入消费金额:");
                    money = scanner.nextDouble();
                    System.out.println("请输入消费店铺");
                    note = scanner.next();
                    //过关斩将的校验
                    if(money <= 0 || money > balance){
                        System.out.println("消费金额不正确");
                        break;
                    }
                    balance -= money;
                    date = new Date();
                    details += "\n" + note + "\t-" + money + "\t" + simpleDateFormat.format(date) +
                            "\t余额\t" + balance;
                    break;
                case "4":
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
                    break;
                default:
                    System.out.println("你选择的有误，请重新选择");
            }






        }while(loop);
        System.out.println("您已经退出系统了~");
    }
}
