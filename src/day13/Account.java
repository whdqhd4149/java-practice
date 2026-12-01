package day13;

/*
    날짜: 2026-12-01 화요일
    주제: 부모 클래스

    [개념]
    - 상속: 기존 클래스으 필드와 메서드를 물려받아 재사용하는 방식
    - 캡슐화: 객체 내부 데이터를 보호하고 외부의 직접적인 접근을 제한하는 방식

    [주의사항]
    - private 필드는 자식 클래스에서도 직접 접근할 수 없음
    - 생성자는 자식 클래스에 상속 되지 않음
 */

public class Account {

    private int accountNumber;
    private int balance;

    // 생성자를 통한 인스턴스 변수 초기화
    public Account(int accountNumber, int balance){
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // 계좌의 공통 정보 출력
    public void displayInfo(){
        System.out.println("계좌번호: " + accountNumber);
        System.out.println("예수금: " + balance + "원");
    }
}
