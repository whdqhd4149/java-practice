package day13;

/*
    날짜: 2026-12-01 화요일
    주제: 추상 메서드 오버라이딩과 예금 계좌 수수료 계산

    [개념]
    - 추상 메서드: 부모에서 기능의 형식을 정의하고 자식에서 구체적인 동작을 구현
    - 오버라이딩: 동일한 메서드를 클래스의 특성에 맞게 재정의하는 방식

    [주의사항]
    - 수수료가 0원이더라도 상속받은 추상 메서드는 반드시 구현해야 함
    - 오버라이딩 시 메서드명과 매개변수의 개수, 자료형, 순서가 동일해야 함
    - 반환 타입이 double이므로 반환값이 필요함
 */

public class SavingsAccount extends BankAccount{

    public SavingsAccount(int accountNumber, int balance){

        // 부모 생성자를 호출하여 공통 필드 초기화
        super(accountNumber, balance);
    }

    // 예금 계좌의 특성에 맞게 추상 메서드 구현
    @Override
    public double calculateFee(){

        double fee;

        // 실습 조건에 따라 예금 계좌의 수수료는 0원
        fee = 0;
        return fee;
    }
}
