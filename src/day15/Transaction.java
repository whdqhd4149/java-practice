package day15;

/*
    날짜: 2026-12-03 목요일
    주제: 인터페이스

    [개념]
    - 인터페이스: 구현 클래스가 지켜야 할 기능의 규칙
    - 인터페이스의 추상 메서드는 public abstract 생략 가능

    [주의사항]
    - 구현 클래스에서 추상 메서드를 반드시 구현해야 함
 */

public interface Transaction {

    void deposit(int amount);
    void withdraw(int amount);
}
