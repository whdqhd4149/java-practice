package day16;

/*
    날짜: 2026-12-07 월요일
    주제: 추상 클래스와 인터페이스의 통합 활용

    [개념]
    - extends: 부모 클래스의 필드와 기능을 상속
    - implements: 인터페이스에 선언된 기능을 구현
    - super(): 부모 생성자 호출
    - @Override: 상속받거나 구현해야 하는 메서드를 재정의

    [주의사항]
    - private 필드는 Getter와 Setter를 통해 접근
    - 입출금액이 0 이하인 경우 거래 제한
    - 출금액이 잔액과 같은 경우 전액 출금 허용
 */


// Account를 상송받고 Transaction의 입출금 기능을 구현
public class
TradingAccount extends Account implements Transaction{

    public TradingAccount(int accountNumber, int balance){

        // 부모 생성자를 호출하여 계좌번호와 잔액 초기화
        super(accountNumber, balance);
    }

    @Override
    public void deposit(int amount) {

        // 입금액이 0 이하인 경우 입금 제한
        if (amount <= 0){
            System.out.println("입금 불가");
        }else {
            // 기존 잔액을 조회한 후 입금액을 더하여 잔액 변경
            setBalance(getBalance() + amount);
        }
    }

    @Override
    public void withdraw(int amount) {

        // 출금액이 잔액을 초과하거나 0 이하인 경우 출금 제한
        // >=가 아닌 >를 사용하여 전액 출금 허용
        if (amount > getBalance() || amount <= 0){
            System.out.println("출금 불가");
        }else {
            // 기존 잔액에서 출금액을 차감하여 잔액 변경
            setBalance(getBalance() - amount);
        }
    }
}
