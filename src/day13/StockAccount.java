package day13;

/*
    날짜: 2026-12-01 화요일
    주제: 자식 클래스와 메서드 오버라이딩

    [개념]
    - 오버라이딩: 부모 클래스의 메서드를 자식 클래스에서 재정의하는 방식
    - super(): 부모 클래스의 생성자를 호출
    - super: 부모 클래스의 멤버에 접근하기 위한 키워드

    [주의사항]
    - super()는 생성자의 첫 번째 문장에 작성해야 함(JDK 17, 21기준)
    - 오버라이딩 시 메서드명과 매개변수는 부모 메서드와 동일해야 함
    - @Override를 사용하면 컴파일러가 올바른 재정의 여부를 확인함
 */

public class StockAccount extends Account{

    private String stockName;

    public StockAccount(int accountNumber, int balance, String stockName){

        // 부모 생성자를 호출하여 공통 필드 초기화
        super(accountNumber, balance);
        this.stockName = stockName;
    }

    @Override
    public void displayInfo() {
        System.out.println();
        // 부모 메서드를 호출하여 기존 기능 재사용
        super.displayInfo();
        // 자식 클래스의 고유 정보 추가 출력
        System.out.println("종목명: " + stockName);
    }
}