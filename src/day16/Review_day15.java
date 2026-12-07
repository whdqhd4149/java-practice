package day16;

/*
    날짜: 2026-12-07 월요일
    주제: 추상 클래스와 인터페이스 복습

    [개념]
    - extends: 부모 클래스를 상속
    - implements: 인터페이스에 선언된 기능을 구현
    - super(): 부모 생성자를 호출하여 필드 초기화
    - @Override: 부모 또는 인터페이스의 메서드를 재정의

    [주의사항]
    - 인터페이스의 기능을 사용하는 클래스는 implements가 필요하지 않음
    - 출금액과 잔액이 같을 경우 전액 출금 가능
    - 입출금액이 0 이하인 경우 거래 제한
 */

public class Review_day15{
    public static void main(String[] args){

        // TradingAccount 객체를 생성하여 구현된 입출금 기능 사용
        TradingAccount tradingAccount = new TradingAccount(1001, 5000000);

        System.out.println("계좌번호: " + tradingAccount.getAccountNumber());
        System.out.println("초기잔액: " + tradingAccount.getBalance() + "원");

        // 정상 입금 검증
        tradingAccount.deposit(1000000);
        System.out.println("정상 입금: " + tradingAccount.getBalance() + "원");

        // 정상 출금 검증
        tradingAccount.withdraw(500000);
        System.out.println("정상 출금: " + tradingAccount.getBalance());

        // 음수 입금 시 기존 잔액이 유지되는지 검증
        tradingAccount.deposit(-100000);
        System.out.println("음수 입금: " + tradingAccount.getBalance() + "원");

        // 잔액을 초과하는 출금 요청이 제한되는지 검증
        tradingAccount.withdraw(6000000);
        System.out.println("잔액 초과 출금: " + tradingAccount.getBalance() + "원");
        tradingAccount.withdraw(5500000);
        System.out.println("잔액 전액 출금: " + tradingAccount.getBalance() + "원");

    }

}
