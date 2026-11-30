package day12;

/*
    날짜: 2026-11-30 월요일
    주제: 상속 복습 - 자식 클래스

    [개념]
    - extends: 부모 클래스를 상속받기 위한 키워드
    - super(): 부모 클래스의 생성자를 호출
    - this: 현재 객체 자신을 참조

    [주의사항]
    - super() 는 생성자의 첫 번째 문장에 작성
    - 부모 생성자의 매개변수에 맞게 값을 전달
    - 자식 클래스의 고유 빌드는 별도로 초기화
 */

public class StockAccount extends Account{

    private String stockName;

    public StockAccount(int accountNumber, int balance, String stockName){

        // 부모 생성자를 호출하여 계좌번호와 예수금 초기화
        super(accountNumber, balance);

        // 자식 클래스의 고유 필드 초기화
        this.stockName = stockName;
    }

    public String getStockName() {
        return stockName;
    }
}
