package day12;

/*
    날짜: 2026-11-30 월요일
    주제: 오버라이딩 - 부모 클래스

    [개념]
    - 오버라이딩: 부모 클래스의 메서드를 자식 클래스에서 재정의하는 것

    [주의사항]
    - private 필드는 자식 클래스에서 직접 접근할 수 없음
    - 부모 메서드가 재정의되더라도 부모 클래스의 기존 메서드는 유지됨
 */

public class BankAccount {

    private int accountNumber;
    private int balance;

    public BankAccount(int accountNumber, int balance){

        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public int getBalance() {
        return balance;
    }

    // 자식 클래스에서 재정의할 공통 계좌 정보 출력 메서드
    public void displayInfo(){
        System.out.println("계좌번호: " + accountNumber);
        System.out.println("예수금: " + balance + "원");

    }
}
