package day16;

/*
    날짜: 2026-12-07 월요일
    주제: 인터페이스 복습

    [개념]
    - interface: 클래스가 구현해야 할 기능의 규칙을 정의
    - implements: 인터페이스를 구현하느 키워드

    [주의사항]
    - 추상 메서드는 구체적인 기능을 구현하지 않고 선언
    - public abstract를 생략해도 자동으로 적용
 */

public interface Transaction {

    // 입금 및 출금 기능의 구현 규칙 정의
    void deposit(int amount);
    void withdraw(int amount);
}
