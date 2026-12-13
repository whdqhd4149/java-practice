package day21;

/*
    날짜: 2026-12-13
    주제: 예외 처리 복습

    [개념]
    - try-catch-finally
    - throw와 throws
    - IllegalArgumentException
    - getMessage()

    [주의사항]
    - throw는 예외를 직접 발생시킨다
    - throws는 메서드에서 발생할 수 있는 예외를 선언한다
    - getMessage()는 메세지를 반환하며 직접 출력하지 않는다
 */


public class Review_day20 {


    static void deposit(int amount) {
        if (amount <= 0){

            throw new IllegalArgumentException("잘못된 입금액");

        }else {

            System.out.println("정상 입금: " + amount + "원");
        }

    }

    public static void main(String[] args){

        try {

            //deposit(-10000);
            deposit(10000);

        }catch (IllegalArgumentException e){

            System.out.println(e.getMessage());

        }finally {

            System.out.println("입금 처리 종료");
        }
    }
}