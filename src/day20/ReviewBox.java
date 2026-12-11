package day20;

// 자료형을 객체 생성 시 지정하는 제네릭 클래스
public class ReviewBox<T> {

    // 지정된 자료형의 값을 저장하는 인스턴스 변수
    private T value;

    // 생성자: 전달받은 값으로 인스턴스 변수 초기화
    public ReviewBox(T value){
        this.value = value;
    }

    // 저장된 값을 T 타입으로 반환
    public T getValue() {
        return value;
    }

    // 전달받은 값으로 기존 값을 변경
    // void: 반환값 없음
    public void setValue(T value) {
        this.value = value;
    }
}
