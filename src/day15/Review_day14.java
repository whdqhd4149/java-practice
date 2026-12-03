package day15;

/*
    날짜: 2026-12-03 목요일
    주제: 인터페이스 복습

    [개념]
    - implements: 인터페이스 구현
    - 캡슐화: 필드의 직접 접근을 제한하고 메서드를 통해 관리
    - 논리 연산자 ||: 하나 이상의 조건이 참이면 true

    [주의사항]
    - 0원 이하의 입출금 차단
    - 잔액을 초과하는 출금 차단
    - 잘못된 입출금 요청 시 기존 잔액 유지
 */

public class Review_day14 implements Transaction{

    private int balance;

    public Review_day14(int balance){
        this.balance = balance;
    }

    public int getBalance() {
        return balance;
    }

    @Override
    public void deposit(int amount) {
        if (amount <= 0){
            System.out.println("입금 불가");
        } else {
            balance += amount;
        }
    }

    @Override
    public void withdraw(int amount) {
        if (amount <= 0 || amount > balance){
            System.out.println("출금 불가");
        } else {
            balance -= amount;
        }
    }

    public static void main(String[] args){

        Review_day14 review_day14 = new Review_day14(5000000);
        System.out.println("초기 잔액: " + review_day14.getBalance() + "원");
        review_day14.deposit(1000000);
        System.out.println("정상 입금: " + review_day14.getBalance() + "원");
        review_day14.withdraw(500000);
        System.out.println("정상 출금: " + review_day14.getBalance() + "원");
        review_day14.deposit(-100000);
        System.out.println("음수 입금: " + review_day14.getBalance() + "원");
        review_day14.withdraw(-100000);
        System.out.println("음수 출금: " + review_day14.getBalance() + "원");
        review_day14.withdraw(10000000);
        System.out.println("잔액 초과 출금: " + review_day14.getBalance() + "원");




    }
}
