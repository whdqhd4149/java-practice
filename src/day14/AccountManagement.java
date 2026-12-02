package day14;

/*
    날짜: 2026-12-02 수요일
    주제: 인터페이스와 다형성

    [개념]
    - 인터페이스 타입으로 구현 클래스의 객체를 참조할 수 있다.
    - 참조변수 타입: 호출 가능한 메서드를 결정
    - 실제 객체 타입: 오버라이딩된 메서드의 실행 내용을 결정

    [주의사항]
    - 인터페이스 타입으로 참조하면 구현 클래스에만 선언된 메서드는 직접 호출할 수 없다.
    - 참조변수의 타이이 변경되어도 실제 객체의 기능이 사라지는 것은 아니다.
 */

public class AccountManagement {
    public static void main(String[] args){

        TradingAccount tradingAccount = new TradingAccount(1001, 5000000);

        // 인터페이스를 활용한 다형성 실습
        // Transaction tradingAccount = new TradingAccount(1001, 5000000);
        // Transaction 타입에서는 deposit(), withdraw() 호출 가능
        // getAccountNumber(), getBalance()는 선언되어 있지 않아 호출 불가

        System.out.println("계좌번호: " + tradingAccount.getAccountNumber());
        System.out.println("초기 잔액: " + tradingAccount.getBalance() + "원");

        // 정상 입금
        tradingAccount.deposit(1000000);
        System.out.println("정상 입금: " + tradingAccount.getBalance() + "원");

        // 정상 출금
        tradingAccount.withdraw(500000);
        System.out.println("정상 출금: " + tradingAccount.getBalance() + "원");

        // 음수 입금 차단 확인
        tradingAccount.deposit(-100000);
        System.out.println("음수 입금: " + tradingAccount.getBalance() + "원");

        // 잔액 초과 출금 차단 확인
        tradingAccount.withdraw(7000000);
        System.out.println("잔액 초과 출금: " + tradingAccount.getBalance()+ "원");

        // 0원 출금 차단 확인
        tradingAccount.withdraw(0);
        System.out.println("0원 출금: " + tradingAccount.getBalance() + "원");
    }
}
