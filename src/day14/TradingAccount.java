package day14;

/*
    날짜: 2026-12-02 수요일
    주제: 인터페이스 구현

    [개념]
    - implements: 인터페이스에서 정의한 기능의 규칙을 구현
    - 오버라이딩: 선언된 메서드의 실제 기능을 재정의

    [주의사항]
    - 일반 클래스는 인터페이스의 모든 추상 메서드를 구현해야 한다.
    - 인터페이스의 추상 메서드 구현 시 접근 제어자는 public으로 선언한다.
    - 유효성 검사에 실패하면 기존 잔액을 유지해야 한다.
 */

public class TradingAccount implements Transaction{

    private int accountNumber;
    private int balance;

    public TradingAccount(int accountNumber, int balance){
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public int getBalance() {
        return balance;
    }

    // 인터페이스에서 선언한 입금 기능 구현
    @Override
    public void deposit(int amount) {
        // 0 이하의 입금 금액 차단
        if (amount <= 0){
            System.out.println("입금 불가");
        }else {
            balance += amount;
        }
    }

    // 인터페이스에서 선언한 출금 기능 구현
    @Override
    public void withdraw(int amount) {
        // 0 이하 또는 잔액을 초과하는 출금 금액 차단
        if (amount <= 0 || amount > balance){
            System.out.println("출금 불가");
        }else {
            balance -= amount;
        }
    }
}
