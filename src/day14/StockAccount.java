package day14;

/*
    날짜: 2026-12-02 수요일
    주제: 추상 메서드 구현 복습

    [개념]
    - 추상 메서드 구현: 부모에서 선언한 메서드의 실제 기능을 자식에서 정의
    - 오버라이딩: 부모의 메서드를 자식 클래스에서 재정의

    [주의사항]
    - 일반 자식 클래스에서 추상 메서드를 구현하지 않으면 컴파일 오류가 발생한다.
    - 오버라이딩 시 메서드명과 매개변수가 일치해야 한다.
 */

public class StockAccount extends Account{

    public StockAccount(int accountNumber, int balance){
        // 부모 생성자를 호출하여 필드 초기화
        super(accountNumber, balance);
    }

    // 부모의 추상 메서드를 오버라이딩하여 실제 기능 구현
    @Override
    public double calculateFee(){
        double fee;
        // 잔액의 0.1%를 수수료로 계산
        fee = getBalance() * 0.001;
        return fee;
    }
}
