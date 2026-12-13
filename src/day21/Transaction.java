package day21;

/*
    날짜: 2026-12-13 일요일
    주제: Java 종합 실습 - 거래 인터페이스

    [개념]
    - 인터페이스(Interface)
    - 추상 메서드(Abstract Method)
    - 구현(Implementation)

    [주의사항]
    - 인터페이스에서는 기능의 규격을 정의한다.
    - 실제 기능은 implements를 사용하는 클래스에서 구현한다.
    - 일반적인 인터페이스 추상 메서드는 public abstract를 생략할 수 있다.
 */

public interface Transaction {

    void deposit(int amount);
    void withdraw(int amount);
}
