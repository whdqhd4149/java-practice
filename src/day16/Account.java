package day16;

/*
    날짜: 2026-12-07 월요일
    주제: 추상 클래스 및 캡슐화 복습

    [개념]
    - abstract: 추상 클래스를 선언하는 키워드
    - private: 외부에서 필드에 직접 접근하는 것을 제한
    - Getter: 필드값 조회
    - Setter: 필드값 변경 및 유효성 검증

    [주의사항]
    - 추상 클래스는 직접 객체를 생성할 수 없음
    - 잔액이 음수가 되지 않도록 유효성 검증 필요
 */


public abstract class Account {

    // private을 사용하여 외부에서 필드에 직접 접근하는 것을 방지
    private int accountNumber;
    private int balance;

    public Account(int accountNumber, int balance){
        this.accountNumber = accountNumber;
        // 객체 생성 시에도 잔액의 유효성 검증을 수행
        setBalance(balance);
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public int getBalance() {
        return balance;
    }

    public void setBalance(int balance) {

        // 잔액이 음수인 경우 기존 잔액을 유지
        if (balance < 0){
            System.out.println("예수금은 음수가 될 수 없습니다.");
        }else {
            this.balance = balance;
        }
    }
}