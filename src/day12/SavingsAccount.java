package day12;

/*
    날짜: 2026-11-30 월요일
    주제: 오버라이딩 - 적금 계좌

    [개념]
    - 메서드 재정의를 통해 객체의 종류에 맞는 동작 구현
    - 부모 메서드 재사용을 통해 코드 중복 감소

    [주의사항]
    - super.메서드명()을 통해 부모의 기존 기능을 실행할 수 있음
    - 부모의 기능과 자식의 고유 기능을 구분하여 작성
 */

public class SavingsAccount extends BankAccount{

    private double interestRate;

    public SavingsAccount(int accountNumber, int balance, double interestRate){

        super(accountNumber, balance);
        this.interestRate = interestRate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    // 부모 클래스의 공통 출력 기능 재사용
    @Override
    public void displayInfo(){

        // 부모 클래스의 공통 출력 기능 재사용
        super.displayInfo();

        // 적금 계좌의 고유 정보 출력
        System.out.println("이자율: " + interestRate + "%");
    }

}
