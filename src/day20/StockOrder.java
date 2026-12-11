package day20;
/*
    날짜: 2026-12-11 금요일
    주제: throw를 활용한 예외 발생

    [개념]
    - throw: 개발자가 직접 예외를 발생시키는 키워드
    - IllegalArgumentException: 잘못된 인자에 대한 예외
    - getMessage(): 예외 메세지를 반환하는 메서드

    [주의사항]
    - throw 실행 이후 해당 실행 흐름은 중단된다
    - 발생한 예외는 적절한 위치에서 처리해야 한다
 */

public class StockOrder {
    public static void main(String[] args){

        // 주문할 종목명과 수량 초기화
        String stockName = "삼성전자";
        int quantity = 0;

        try {
            // 주문 수량 유효성 검사
            if(quantity <= 0){

                // 잘못된 주문 수량에 대해 직접 예외 발생
                // 예외 객체 생성 시 메시지 전달
                throw new IllegalArgumentException("주문 수량은 1주 이상이어야 합니다");
            }

            // 예외가 발생하지 않은 경우에만 주문 정보 출력
            System.out.println("종목명: " + stockName);
            System.out.println("주문 수량: " + quantity + "주");

        }catch (IllegalArgumentException e){

            // throw에서 발생시킨 예외 객체를 e로 받음
            // 예외 객체에 저장된 메시지를 반환받아 출력
            System.out.println(e.getMessage());

        }finally {

            // 예외 발생 여부와 관계없이 실행
            System.out.println("주문 처리 종료");
        }
    }
}
