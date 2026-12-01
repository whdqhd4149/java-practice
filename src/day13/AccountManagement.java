package day13;

/*
    날짜: 2026-12-01 화요일
    주제: 추상 클래스와 다형성을 활용한 계좌별 수수료 관리

    [개념]
    - 다형성(Polymorphism): 부모 타입으로 서로 다른 자식 객체를 참조하고 동일한 메서드 호출로 서로 다른 동작을 수행할 수 있는 특성
    - 동적 바인딩(Dynamic Binding): 실행 시 실제 객체 타입에 따라 호출할 메서드가 결정되는 방식

    [주의사항]
    - 추상 클래스는 직접 객체를 생성할 수 없지만 참조 변수의 타입으로 사용 가능
    - 참조 변수의 타입과 실제 객체의 타입을 구분해야 함
    - 반복문에서는 현재 인덱스에 해당하는 객체의 메서드를 호출해야 함
    - 반환값이 있는 메서드는 호출만으로 결과가 출력되지 않음
 */

public class AccountManagement {
    public static void main(String[] args) {

        // 추상 부모 타입으로 서로 다른 자식 객체 참조
        BankAccount tradingAccount = new TradingAccount(1001, 5000000);
        BankAccount savingsAccount = new SavingsAccount(1002, 3000000);

        // 부모 타입의 배열에 자식 객체의 참조값 저장
        BankAccount accounts[] = {tradingAccount, savingsAccount};

        for (int i = 0; i < accounts.length; i++){

            // 부모 클래스에서 상속받은 일반 메서드 호출
            accounts[i].displayInfo();

            // 실제 객체 타입에 따라 오버라이딩된 수수료 계산 메서드 실행
            System.out.println("수수료: " + accounts[i].calculateFee() + "원");
            System.out.println();
        }
    }
}
