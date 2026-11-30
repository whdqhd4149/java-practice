package day12;

/*
    날짜: 2026-11-30 월요일
    주제: 상속 복습 - 주식 계좌 객체 생성 및 정보 출력

    [개념]
    - 자식 객체는 부모 클래스의 접근 가능한 메서드를 사용할 수 있음
    - 상속을 통해 코드의 중복을 줄이고 재사용성을 높일 수 있음

    [주의사항]
    - 자식 클래스는 부모 클래스의 private 필드에 직접 접근할 수 없음
    - 부모 클래스의 public Getter를 통해 필드값에 접근
    - 자식 객체 생성 시 부모 생성자도 함께 호출됨
 */


public class Review_day11 {
    public static void main(String[] args){

        // 자식 클래스 객체 생성
        StockAccount stockAccount = new StockAccount(1001, 5000000, "삼성전자");

        // 부모 클래스로부터 상속받은 Getter 사용
        System.out.println("계좌번호: " + stockAccount.getAccountNumber());
        System.out.println("예수금: " + stockAccount.getBalance() + "원");

        // 자식 클래스에서 정의한 Getter 사용
        System.out.println("종목명: " + stockAccount.getStockName());
    }
}
