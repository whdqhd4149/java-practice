package day12;

/*
    날짜: 2026-11-30 월요일
    주제: 상속 복습 - 부모 클래스

    [개념]
    - 상속: 부모 클래스의 필드와 메서드를 자식 클래스에서 재사용하는 것
    - 캡슐화: 객체 내부 데이터를 외부에서 직접 접근하지 못하도록 보호하는 것

    [주의사항]
    - private 필드는 자식 클래스에서도 직접 접근할 수 없음
    - private 필드의 값은 Getter를 통해 조회
 */

public class Account {

    private int accountNumber;
    private int balance;

    public Account(int accountNumber, int balance){

        this.accountNumber = accountNumber;
        this.balance =  balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public int getBalance() {
        return balance;
    }
}
