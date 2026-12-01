package day13;

/*
    날짜: 2026-12-01 화요일
    주제: 상속, 오버라이딩, 다형성 복습

    [개념]
    - 다형성: 부모 타입으로 서로 다른 자식 객체를 참조할 수 있는 특성
    - 동적 바인딩: 실행 시 실제 객체 타입에 따라 재정의된 메서드가 호출되는 방식

    [주의사항]
    - 부모 타입으로 참조하더라도 실제 객체의 타입은 변경되지 않음
    - 부모 타입으로는 자식 클래스에만 선언된 메서드를 직접 호출할 수 없음
 */

public class Review_day12 {

    public static void main(String[] args){

        Account account = new Account(1001, 5000000);

        // 부모 타입으로 자식 객체 참조
        Account stockAccount = new StockAccount(1002, 3000000, "삼성전자");

//        account.displayInfo();
//        System.out.println();
//        stockAccount.displayInfo();

        // 부모 타입의 배여레 서로 다른 객체 저장
        Account accounts [] = {account, stockAccount};

        for (int i = 0; i< accounts.length; i++){

            // 실제 객체 타입에 따라 해당 메서드 홏ㄹf
            accounts[i].displayInfo();
        }
    }
}
