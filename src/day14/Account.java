package day14;

/*
    날짜: 2026-12-02 수요일
    주제: 추상 클래스 복습

    [개념]
    - 추상 클래스: 공통 속성과 기능을 정의하는 클래스
    - 추상 메서드: 기능의 선언만 하고 구현은 자식 클래스에 맡기는 메서드

    [주의사항]
    - 추상 클래스는 직접 객체를 생성할 수 없다.
    - 추상 메서드는 중괄호 없이 세미콜론으로 선언한다.
 */

public abstract class Account {

    private int accountNumber;
    private int balance;

    // 생성자를 통한 필드 초기화
    public Account(int accountNumber, int balance){
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public int getBalance() {
        return balance;
    }

    // 수수료 계산의 실제 구현은 자식 클래스에 맡김
    public abstract double calculateFee();
}
