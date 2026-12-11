package day20;

/*
    날짜: 2026-12-11 금요일
    주제: 제네릭(Generic) 복습

    [개념]
    - <T>: 자료형을 사용할 때 지정
    - 제네릭을 통한 코드 재사용
    - 래퍼 클래스 사용

    [주의사항]
    - 제네릭에는 기본 자료형을 사용할 수 없다
 */

public class Review_day19 {
    public static void main(String[] args){

        // 하나의 제네릭 클래스로 서로 다른 자료형의 객체 생성
        ReviewBox<String> stockName = new ReviewBox<>("삼성전자");
        ReviewBox<Integer> quantity = new ReviewBox<>(100);
        ReviewBox<Double> earningsRate = new ReviewBox<>(3.5);

        // Getter를 사용하여 객체에 저장된 값 조회
        System.out.println("종목명: " + stockName.getValue());
        System.out.println("보유 수량: " + quantity.getValue() + "주");
        System.out.println("수익률: " + earningsRate.getValue() + "%");

        // Setter를 사용하여 종목명 변경 및 조회
        stockName.setValue("SK하이닉스");
        System.out.println("변경된 종목명: " + stockName.getValue());

        // 보유 수량 변경 및 조회
        quantity.setValue(200);
        System.out.println("변경된 보유 수량: " + quantity.getValue() + "주");

        // 수익률 변경 및 조회
        earningsRate.setValue(5.5);
        System.out.println("변경된 수익률: " + earningsRate.getValue() + "%");
    }
}