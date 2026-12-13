package day21;

/*
    날짜: 2026-12-13 일요일
    주제: Java 종합 실습 - 주식 계좌 구현

    [개념]
    - 상속(Inheritance)
    - 구현(Implementation)
    - 오버라이딩(Overriding)
    - super를 활용한 부모 생성자 호출
    - 예외 처리(Exception Handling)

    [주의사항]
    - 부모 클래스의 private 필드에는 직접 접근할 수 없다.
    - 입금액과 출금액은 0보다 커야한다.
    - 출금액은 현재 잔액을 초과할 수 없다.
    - 추상 메서드는 반드시 구현한다.
 */

public class TradingAccount extends Account implements Transaction{

    public TradingAccount(int accountNumber, int balance){
        super(accountNumber, balance);
    }

    @Override
    public void withdraw(int amount) {
        if (amount <= 0){
            throw new IllegalArgumentException("출금액은 0보다 커야 합니다.");
        }else if (amount > getBalance()){
            throw new IllegalArgumentException("잔액이 부족합니다.");
        }else{
            setBalance(getBalance() - amount);
            System.out.println("정상 출금: " + getBalance()+ "원");
        }
    }

    @Override
    public void deposit(int amount) {
        if (amount <= 0){
            throw new IllegalArgumentException("입금액은 0보다 커야 합니다.");
        }else {
            setBalance(getBalance() + amount);
            System.out.println("정상 입금: " + getBalance() + "원");
        }
    }

    @Override
    public double calculateFee(int amount) {
        if (amount <= 0){
            throw new IllegalArgumentException("거래금액은 0보다 커야 합니다.");
        }
        return amount * 0.0015;
    }
}
