package day20;

/*
    날짜: 2026-12-11 금요일
    주제: 예외 처리(Exception Handling)

    [개념]
    - Exception: 프로그램 실행 중 발생하는 예외
    - try: 예외 발생 가능성이 있는 코드 실행
    - catch: 발생한 예외 처리
    - finally: 예외 발생 여부와 관계없이 실행

    [주의사항]
    - 처리되지 않은 예외는 정상적인 실행 흐름을 중단시킨다
    - 예외가 발생하는 원인에 맞게 처리해야 한다
 */

public class ExceptionTest {
    public static void main(String[] args){

        // 거래 금액과 주식 수량 초기화
        int balance = 1000000;
        int quantity = 0;
//        int result = balance / quantity;
//
//        System.out.println(result);
//        System.out.println("거래 종료");

//        try {
//            int result = balance / quantity;
//            System.out.println(result);
//        } catch (ArithmeticException e) {
//            System.out.println("주식 수량은 0일 수 없습니다");
//             System.out.println();
//        }
//        System.out.println("거래 종료");

        try{
            // 거래 금액을 주식 수량으로 나누어 계산
            // quantity가 0이면 ArithmeticException 발생
            int result = balance / quantity;

            // 예외가 발생하지 않은 경우에만 실행
            System.out.println(result);

        }catch (ArithmeticException e){

            // 산술 연산 예외 발생 시 실행
            System.out.println("주식 수량은 0일 수 없습니다.");

            // 예외 객체에 저장된 원인 메세지를 반환받아 출력
            System.out.println("예외 원인: " + e.getMessage());
        }finally {

            // 예외 발생 여부와 관계없이 실행
            System.out.println("거래 종료");
        }
    }
}
