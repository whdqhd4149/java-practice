package day19;

/*
    날짜: 2026-12-10 목요일
    주제: 제네릭 클래스 활용

    [개념]
    - 객체 생성 시 사용할 데이터 타입을 지정한다.
    - 동일한 클래스로 다양한 타입의 객체를 생성할 수 있다.

    [주의사항]
    - 지정된 타입과 다른 데이터를 저장할 수 없다
    - 기본 자료형 대신 래퍼 클래스를 사용한다
 */



public class StockManagement {
    public static void main(String[] args) {

        // 동일한 클래스를 사용하여 서로 다른 타입의 객체 생성
        StockBox<String> stockName = new StockBox<>("삼성전자");

        // int에서 Integer로 오토박싱
        StockBox<Integer> stockQuantity = new StockBox<>(100);

        // double에서 Double로 오토박싱
        StockBox<Double> stockPrice = new StockBox<>(72500.0);

        // Getter를 사용하여 객체 내부에 저장된 값 출력
        System.out.println("[초기 보유 종목]");
        System.out.println("종목명: " + stockName.getValue());
        System.out.println("보유 수량: " + stockQuantity.getValue() + "주");
        System.out.println("현재가: " + stockPrice.getValue() + "원");

        // Setter를 사용하여 저장된 데이터 변경
        stockName.setValue("SK하이닉스");
        stockQuantity.setValue(200);
        stockPrice.setValue(185000.0);

        // 변경된 데이터 출력
        System.out.println("\n[변경 후 보유 종목]");
        System.out.println("종목명: " + stockName.getValue());
        System.out.println("보유 수량: " + stockQuantity.getValue() + "주");
        System.out.println("현재가: " + stockPrice.getValue() + "원");

        // 타입 안정성 확인
        // 지정된 타입과 다른 데이터를 전달하면 컴파일 오류 발생
//        stockName.setValue(100);
//        stockQuantity.setValue("삼성전자");
//        stockPrice.setValue("185000");

        // 제네릭 메서드 호출
        // 전달하는 인수에 따라 T의 타입을 컴파일러가 추론
        System.out.println("\n[제네릭 메서드 실습]");
        printStock("삼성전자");
        printStock(100);
        printStock(72500.0);
    }

    // 제네릭 메서드 선언
    // 반환형 앞에 <T>를 선언하여 타입 매개변수 정의
    // static을 사용하여 객체 생성 없이 호출 가능
    public static <T> void printStock(T value){

        // 전달받은 타입의 데이터를 출력
        System.out.println(value);
    }


}