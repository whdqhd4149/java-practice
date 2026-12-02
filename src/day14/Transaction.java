package day14;

/*
    날짜: 2026-12-02 수요일
    주제: 인터페이스 선언

    [개념]
    - 인터페이스: 클래스가 구현해야 하는 기능의 규칙을 정의
    - 추상 메서드: 실제 기능 없이 메서드만 선언

    [주의사항]
    - 인터페이스의 추상 메서드는 public abstract 생략 가능
    - 인터페이스는 직접 객체를 생성할 수 없다.
 */

public interface Transaction {

    // 입금 및 출금 기능의 구현 규칙 정의
    void deposit(int amount);
    void withdraw(int amount);

    // int getBalance();
}
