package day15;

/*
    날짜: 2026-12-03 목요일
    주제: 객체지향 종합 실습 및 다형성

    [개념]
    - 다형성: 하나의 객체를 여러 타입으로 참조할 수 있는 특성
    - 참조 변수의 타입: 호출 가능한 메서드의 범위 결정
    - 실제 객체의 타입: 오버라이딩된 메서드의 실행 내용 결정
    - 반환값: 메서드 실행 후 호출한 위치로 전달되는 값

    [주의사항]
    - 참조 변수의 타입에 따라 호출 가능한 메서드가 달라짐
    - 메서드 호출과 반환값 활용을 구분해야 함
    - 잘못된 입출금 이후에도 기존 예수금 유지 여부 확인
 */

public class AccountManagement {
    public static void main(String[] args){

        // TradingAccount 타입: 상속 및 구현한 기능 모두 호출 가능
        TradingAccount tradingAccount = new TradingAccount(1001, 5000000);

        // Account 타입: 입출금 메서드 호출 불가
        // Account tradingAccount = new TradingAccount(1001, 5000000);

        // Transaction 타입: 입출금 메서드만 호출 가능
        // Transaction tradingAccount = new TradingAccount(1001, 5000000);

        System.out.println("계좌번호: " + tradingAccount.getAccountNumber());
        System.out.println("초기 예수금: " + tradingAccount.getBalance() + "원");
        tradingAccount.deposit(1000000);
        System.out.println("입금 후 예수금: " + tradingAccount.getBalance() + "원");
        tradingAccount.withdraw(500000);
        System.out.println("출금 후 예수금: " + tradingAccount.getBalance() + "원");
        tradingAccount.deposit(-100000);
        tradingAccount.withdraw(-100000);
        tradingAccount.withdraw(10000000);
        // 수수료 계산 메서드의 반환값을 지역 변수에 저장
        double fee = tradingAccount.calculateFee(1000000);
        System.out.println("수수료: " + fee + "원");

        // 수수료 계산 메서드의 반환값을 직접 출력
        System.out.println("수수료: " + tradingAccount.calculateFee(1000000) + "원");
        System.out.println("최종 예수금: " + tradingAccount.getBalance() + "원");

    }
}
