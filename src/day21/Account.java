package day21;

/*
    날짜: 2026-12-13 일요일
    주제: Java 종합 실습 - 계좌 기본 클래스

    [개념]
    - 추상 클래스(Abstract Class)
    - 캡슐화(Encapsulation)
    - 생성자(Constructor)
    - 추상 메서드(Abstract Method)
    - 예외 처리(Exception Handling)

    [주의사항]
    - 필드는 private으로 선언한다
    - 잔액은 음수가 될 수 없다
    - 추상 메서드는 자식 클래스에서 구현한다
 */

public abstract class Account {

    private int accountNumber;
    private int balance;

    public Account (int accountNumber, int balance){
        this.accountNumber = accountNumber;
        setBalance(balance);
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public int getBalance() {
        return balance;
    }

    public void setBalance(int balance) {
        if (balance < 0){
            throw new IllegalArgumentException("잔액은 음수가 될 수 없습니다.");
        }else {
            this.balance = balance;
        }
    }

    public abstract double calculateFee(int amount);

}
