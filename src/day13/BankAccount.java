package day13;

/*
    날짜: 2026-12-01 화요일
    주제: 추상 클래스와 추상 메서드

    [개념]
    - 추상화(Abstraction): 필요한 특징과 기능을 추출하여 정의하는 객체지향 개념
    - 추상 클래스: 직접 객체를 생성할 수 없으며 자식 클래스의 기본 틀이 되는 클래스
    - 추상 메서드: 구현부 없이 선언만 존재하는 메서드

    [주의사항]
    - 추상 클래스는 직접 객체를 생성할 수 없음
    - 추상 메서드는 중괄호 없이 세미콜론으로 선언
    - 추상 클래스에도 필드, 생성자, 일반 메서드 선언 가능
    - 같은 클래스 내부에서는 private 필드에 직접 접근 가능
 */

public abstract class BankAccount {

    private int accountNumber;
    private int balance;

    // 자식 객체 생성 시 부모 클래스의 필드 초기화
    public BankAccount(int accountNumber, int balance){
        this.accountNumber = accountNumber;
        this.balance = balance;

    }

    public int getAccountNumber() {
        return accountNumber;
    }

    // 자식 클래스에서 private 필드의 값을 조회하기 위한 Getter
    public int getBalance() {
        return balance;
    }

    // 자식 클래스에서 그대로 상속받아 사용할 수 있는 일반 메서드
    public void displayInfo(){
        System.out.println("계좌번호: " + accountNumber);
        System.out.println("잔액 : " + balance + "원");
    }

    // 기능의 형식만 선언하고 구체적인 구현은 자식 클래스에 맡김
    public abstract double calculateFee();

}
