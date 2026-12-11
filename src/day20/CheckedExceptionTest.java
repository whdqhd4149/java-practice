package day20;

/*
    날짜: 2026-12-11
    주제: 검사 예외(Checked Exception)

    [개념]
    - IOException: 입출력 과정에서 발생하는 예외
    - Checked Exception: 컴파일러가 예외 처리 또는 선언을 강제하는 예외
    - throws: 발생 가능한 예외 선언
    - 예외 전파: 처리되지 않은 예외가 호출한 메서드로 전달되는 과정

    [주의사항]
    - 직접 처리하지 않는 검사 예외는 throws로 선언해야 한다.
    - throws 자체가 예외를 처리하는 것은 아니다.
 */

import java.io.IOException;

public class CheckedExceptionTest {

    // IOException이 발생할 수 있음을 선언
    public static void readFile()throws IOException{

        // 파일 읽기 실패 상황을 가정하여 직접 예외 발생
        throw new IOException("파일을 읽을 수 없습니다.");
    }
    public static void main(String[] args){
        try {
            // 파일 읽기 메서드 호출
            // 발생한 IOException은 main으로 전달
            readFile();

        }catch (IOException e){

            // readFile에서 전달된 검사 예외 처리
            // 예외 메시지를 반환받아 출력
            System.out.println(e.getMessage());
        }finally {

            // 예외 발생 여부와 관계없이 실행
            System.out.println("파일 처리 종료");
        }
    }
}
