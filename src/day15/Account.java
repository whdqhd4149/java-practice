package day15;

/*
    날짜: 2026-12-03 목요일
    주제: 추상 클래스와 캡슐화

    [개념]
    - abstract class: 공통 속성과 기능을 정의하는 추상 클래스
    - abstract method: 구현부 없이 선언된 메서드
    - Getter: 필드의 값 조회
    - Setter: 필드의 값 변견

    [주의사항]
    - 추상 클래스는 직접 객체 생성 불가
    - 생성자에서 Setter를 호출하여 유효성 검증 재사용
    - Setter 내부에서 자기 자신을 반복 호출하지 않도록 주의
    - 예수금은 음수가 될 수 없음
 */

public abstract class Account {

    private int accountNumber;
    private int balance;

    public Account(int accountNumber, int balance){
        this.accountNumber = accountNumber;
        // 초기 예수금의 유효성 검증을 위해 Setter 호출
        setBalance(balance);
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public int getBalance() {
        return balance;
    }

    public void setBalance(int balance) {

        if (balance < 0){
            System.out.println("예수금은 음수가 될 수 없습니다.");
        } else {
            // 유효성 검증을 통과한 값을 인스턴스 변수에 저장
            this.balance = balance;
        }
    }

    public abstract double calculateFee(int amount);
}
