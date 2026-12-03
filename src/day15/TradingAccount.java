package day15;

/*
    날짜: 2026-12-03 목요일
    주제: 상속과 인터페이스 종합 실습

    [개념]
    - extends: 부모 클래스의 속성과 기능 상속
    - implements: 인터페이스 구현
    - suepr(): 부모 생성자 호출
    - Override: 상속받거나 구현해야 하는 메서드 재정의

    [주의사항]
    - 부모 클래스의 private 필드는 직접 접근 불가
    - Getter로 기존 값을 조회하고 Setter로 변경된 값 저장
    - 수수료는 전체 예수금이 아닌 거래금액을 기준으로 계산
    - 수수료 계산 결과를 예수금에서 차감하지 않음
 */

public class TradingAccount extends Account implements Transaction{

   public TradingAccount(int accountNumber, int balance){
       // 부모 생성자를 호출하여 계좌번호와 예수금 초기화
       super(accountNumber, balance);
   }

    @Override
    public void deposit(int amount) {
        if (amount <= 0){
            System.out.println("입금 불가");
        } else {
            // 기존 예수금 조회 -> 입금액 합산 -> 변경된 예수금 저장
            setBalance(getBalance() + amount);
        }
    }

    @Override
    public void withdraw(int amount) {
        if (amount <= 0 || getBalance() < amount){
            System.out.println("출금 불가");
        } else {
            // 기존 예수금 조회 -> 출금액 차감 -> 변경된 예수금 저장
            setBalance(getBalance() - amount);
        }
    }

    @Override
    public double calculateFee(int amount) {

       double fee;
       // 거래금액을 기준으로 수수료 0.15% 계산
       fee = amount * 0.0015;
       return fee;
    }
}
