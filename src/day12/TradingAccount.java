package day12;

/*
    날짜: 2026-11-30 월요일
    주제: 오버라이딩 - 주식 계좌

    [개념]
    - @Override: 부모 메서드의 재정의 여부를 컴파일러가 검증
    - super(): 부모 클래스의 생성자 호출
    - super.메서드명(): 부모 클래스의 메서드 호출

    [주의사항]
    - 오버라이딩 시 메서드 이름과 매개변수의 자료형, 개수, 순서가 동일해야 함
    - 부모 메서드보다 접근 범위를 좁게 설정할 수 없음
    - @Override는 필수는 아니지만 오류 방지를 위해 사용을 권장
 */

public class TradingAccount extends BankAccount{

    private String stockName;

    public TradingAccount(int accountNumber, int balance, String stockName){
        super(accountNumber, balance);
        this.stockName = stockName;
    }

    public String getStockName() {
        return stockName;
    }

    // 부모 메서드 재정의
    @Override
    public void displayInfo(){

        //System.out.println("계좌번호: " + getAccountNumber());
        //System.out.println("예수금: " + getBalance() + "원");

        // 부모 메서드를 호출하여 기존 출력 기능 재사용
        super.displayInfo();

        // 자식 클래스 고유 정보 출력
        System.out.println("종목명: " + getStockName());
    }
}
