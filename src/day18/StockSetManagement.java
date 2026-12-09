package day18;

/*
    날짜: 2026-12-09 수요일
    주제: HashSet을 활용한 관심 종목 등록 및 중복 방지

    [개념]
    - add()의 반환값을 활용한 등록 성공 및 실패 판단
    - 배열과 반복문을 활용한 반복 코드 최소화
    - clear()를 활용한 전체 데이터 삭제
    - isEmpty()를 활용한 데이터 상태 확인

    [주의사항]
    - add()는 새로운 데이터가 추가되면 true를 반환
    - 이미 존재하는 데이터라면 false를 반환
    - clear()는 반환값이 없는 void 메서드
    - isEmpty()는 데이터를 변경하지 않고 상태만 확인
 */

import java.util.HashSet;

public class StockSetManagement {
    public static void main(String[] args){

        // 실제 등록된 관심 종목을 저장할 HashSet 생성
        HashSet<String> stocks = new HashSet<>();

        // 등록을 시도할 종목을 배열에 저장
        // 중복 등록 여부를 확인하기 위해 삼성전자를 두 번 포함
        String[] name = {"삼성전자", "SK하이닉스", "현대차", "삼성전자"};

        // 배열의 길이만큼 반복하여 종목을 하나씩 등록
        for (int i = 0; i < name.length; i++){

            // add()를 실행하여 종목을 등록하고 반환값으로 성공 여부 판단
            if (stocks.add(name[i])){

                // true: 새로운 종목이 정상적으로 등록됨
                System.out.println(name[i] + " 등록 성공");
            }else{

                // false: 이미 존재하는 종목이므로 추가되지 않음
                System.out.println(name[i] + ": 이미 등록된 종목입니다.");
            }
        }

        // 모든 종목의 등록 시도가 끝난 후 실제 등록 개수 출력
        System.out.println("전체 등록 종목: " + stocks.size() + "개" );

        System.out.println("[관심 종목 목록]");

        // HashSet에 등록된 종목을 하나씩 stock에 담아 출력
        // 기존 배열 변수명 name과 중복되지 않도록 stock 사용
        for (String stock: stocks){
            System.out.println(stock);
        }

        // clear(): HashSet에 저장된 모든 데이터 삭제
        stocks.clear();

        // 삭제 후 HashSet의 실제 상태확인
        // 데이터가 없으면 [] 출력
        System.out.println(stocks);

        // isEmpty(): HashSet이 비어 있는지 확인
        if (stocks.isEmpty()){

            // true: 저장된 데이터가 없음
            System.out.println("전체 종목 삭제 완료");
        }else{

            // false: 저장된 데이터가 남아 있음
            System.out.println("전체 종목 삭제 실패");
        }

        // isEmpty()의 실제 반환값 출력
        System.out.println("관심 종목 비어 있음: " + stocks.isEmpty());
    }
}
