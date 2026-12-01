package day13;

/*
    날짜: 2026-12-01 화요일
    주제: 추상 메서드 오버라이딩과 주식 계좌 수수료 계산

    [개념]
    - 오버라이딩(Overriding): 부모 클래스의 메서드를 자식 클래스에서 재정의하는 방식
    - 지역변수: 선언된 메서드 또는 블록 내부에서만 사용할 수 있는 변수

    [주의사항]
    - 일반 자식 클래스는 상속받은 추상 메서드를 반드시 구현해야 함
    - 부모의 private 필드는 자식 클래스에서 직접 접근할 수 없음
    - 이미 구현된 일반 메서드는 오버라이딩 없이 사용 가능
    - 0.1%를 소수로 표현하면 0.001
 */

public class TradingAccount extends BankAccount{

    public TradingAccount(int accountNumber, int balance){

        // 부모 생성자를 호출하여 공통 필드 초기화
        super(accountNumber,balance);
    }

    // 부모의 추상 메서드를 오버라이딩하여 구체적인 기능 구현
    @Override
    public double calculateFee(){

        double fee;

        // 상속받은 Getter를 활용하여 잔액 조회 및 수수료 계산
        fee = getBalance() * 0.001;

        // 계산된 수수료 반환
        return fee;
    }
}
