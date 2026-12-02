package day14;

/*
   날짜: 2026-12-02 수요일
   주제: 추상 클래스와 다형성 복습

   [개념]
   - 다형성: 부모 타입의 참조변수로 자식 객체를 참조할 수 있는 성질
   - 오버라이딩된 메서드는 실제 객체의 메서드가 실행된다.

   [주의사항]
   - 추상 클래스는 직접 객체를 생성할 수 없지만 참조변수의 타입으로 사용할 수 있다.
 */

public class Review_day13 {
    public static void main(String[] args){

        // 부모 타입의 참조변수로 자식 객체 참조
        Account stockAccount = new StockAccount(1001, 5000000);

        System.out.println("계좌번호: " + stockAccount.getAccountNumber());
        System.out.println("잔액: " + stockAccount.getBalance() + "원");

        // 실제 객체인 StockAccount의 수수료 계산 메서드 실행
        System.out.println("수수료: " + stockAccount.calculateFee() + "원");
    }
}