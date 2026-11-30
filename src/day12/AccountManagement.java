package day12;

/*
    날짜: 2026-11-30 월요일
    주제: 다형성과 업캐스팅

    [개념]
    - 다형성: 하나의 부모 타입으로 여러 자식 객체를 다루고 실제 객체에 따라 서로 다른 동작을 수행하는 것
    - 업캐스팅: 부모 타입의 참조변수로 자식 객체를 참조하는 것
    - IS-A 관계: 자식 클래스가 부모 클래스의 한 종류에 해당하는 관계

    [주의사항]
    - 참조변수의 타입을 기준으로 호출 가능한 메서드가 결정됨
    - 오버라이딩된 메서드는 실제 객체의 타입을 기준으로 실행됨
    - 업캐스팅 시 자식 클래스의 고유 메서드는 직접 호출할 수 없음
    - 객체 배열에는 객체 자체가 아닌 객체의 참조값이 저장됨
 */

public class AccountManagement {
    public static void main(String[] args){

        BankAccount bankAccount = new BankAccount(1001, 5000000);

        // TradingAccount tradingAccount = new TradingAccount(1002, 3000000, "삼성전자");
        // SavingsAccount savingsAccount = new SavingsAccount(1003, 10000000, 3.5);
        // 업캐스팅: 부모 타입으로 자식 객체 참조
        BankAccount tradingAccount = new TradingAccount(1002, 3000000, "삼성전자");
        BankAccount savingsAccount = new SavingsAccount(1003, 10000000, 3.5);

        // 다형성: 동일한 부모 타입의 배열에 서로 다른 계좌 객체 저장
        BankAccount accounts [] = {bankAccount, tradingAccount, savingsAccount};

        for (int i = 0; i < accounts.length; i++){

            // 실제 객체에 따라 오버라이딩된 메서드 실행
            accounts[i].displayInfo();

        }

//        bankAccount.displayInfo();
//        System.out.println();
//        tradingAccount.displayInfo();
//        System.out.println();
//        savingsAccount.displayInfo();
        // System.out.println(tradingAccount.getStockName());
    }
}
