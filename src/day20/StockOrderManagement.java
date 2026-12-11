package day20;

/*
    날짜: 2026-12-11 금요일
    주제: throws를 활용한 예외 전달

    [개념]
    - throw: 직접 예외 발생
    - throws: 발생 가능한 예외 선언
    - 예외 전파: 처리되지 않은 예외가 호출한 메서드로 전달되는 과정

    [주의사항]
    - throws 자체가 예외를 처리하는 것은 아니다.
    - IllegalArgumentException은 비검사 예외이므로 throws 생략이 가능하다
 */

public class StockOrderManagement {

    // 주문 수량을 검증하는 메서드
    // throws: 해당 메서드에서 발생 가능한 예외 선언
    public static void validateQuantity(int quantity){

        // 주문 수량이 0 이하인지 검사
        if (quantity <= 0){

            // 잘못된 주문 수량에 대해 직접 예외 발생
            // 발생한 예외는 호출한 메서드로 전달
            throw new IllegalArgumentException("주문 수량은 1주 이상이어야 합니다.");
        }
    }
    public static void main(String[] args){

        // 주문 종목명과 수량 초기화
        String stockName = "삼성전자";
        int quantity = 0;

        try{
            // 주문 수량 검증 메서드 호출
            validateQuantity(quantity);

            // 검증을 통과한 경우에만 주문 정보 출력
            System.out.println("종목명: " + stockName);
            System.out.println("주문 수량: " + quantity + "주");

        }catch (IllegalArgumentException e){

            // validateQuantity에서 전달된 예외 처리
            // 예외 메시지를 반환받아 출력
            System.out.println(e.getMessage());

        }finally {

            // 예외 발생 여부와 관계없이 실행
            System.out.println("주문 처리 종료");
        }
    }
}
