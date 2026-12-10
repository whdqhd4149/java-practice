package day19;
/*
    날짜: 2026-12-10 목요일
    주제: 제네릭 클래스(Generic Class)

    [개념]
    - 사용할 데이터 타입을 클래스 사용 시 지정한다
    - T는 Type을 의미하는 타입 매개변수이다
    - 하나의 클래스로 다양한 타입을 처리할 수 있다

    [장점]
    - 코드 재사용성 향상
    - 타입 안정성 확보
    - 불필요한 형변환 감소

    [주의사항]
    - 기본 자료형(int, double 등)은 직접 사용할 수 없다.
    - 래퍼 클래스(Integer, Double 등)를 사용해야 한다.
 */

public class StockBox<T> {

    // 객체의 타입을 지정할 때 결정되는 자료형 T
    private T value;

    // 생성자를 통해 전달받은 값으로 필드 초기화
    public StockBox(T value){
        this.value = value;
    }

    // 저장된 데이터를 지정된 타입으로 반환
    public T getValue() {
        return value;
    }

    // 기존 데이터를 새로운 값으로 변경
    public void setValue(T value) {
        this.value = value;
    }
}
