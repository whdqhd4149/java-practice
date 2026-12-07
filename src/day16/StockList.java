package day16;

/*
    날짜: 2026-12-07 월요일
    제주: 컬렉션(Collection)과 ArrayList

    [개념]
    - Collection: 여러 데이터를 저장하고 관리하기 위한 인터페이스
    - ArrayList: 데이터 개수에 따라 크기가 변하는 리스트
    - Generic: 저장할 데이터의 타입을 지정하는 문법
    - add(): 데이터 추가
    - get(): 데이터 조회
    - set(): 기존 데이터 변경
    - remove(): 데이터 삭제
    - size(): 전체 데이터 개수 반환
    - contains(): 특정 데이터의 존재 여부 확인
    - clear(): 전체 데이터 삭제
    - isEmpty(): 리스트가 비어 있는지 확인

    [주의사항]
    - 인덱스는 0부터 시작
    - 데이터 삭제 시 뒤에 있는 데이터의 인덱스가 앞으로 이동
    - 배열의 length 대신 size() 사용
    - 배열의 인덱스 접근 대신 get() 사용
    - contains()와 isEmpty()는 boolean 타입을 반환
    - 존재하지 않는 인덱스에 접근하면 IndexOutOfBoundsException 발생
 */

import java.util.ArrayList;

public class StockList {
    public static void main(String[] args){

        // 제네릭을 통해 저장할 데이터의 타입을 String으로 제한
        ArrayList<String> stocks = new ArrayList<>();

        // add()를 사용하여 리스트에 데이터 추가
        stocks.add("삼성전자");
        stocks.add("하이닉스");
        stocks.add("현대차");

        System.out.println("초기 보유 종목: " + stocks);

        // 크기를 별도로 재설정하지 않고 새로운 데이터 추가 기능
        stocks.add("NAVER");
        System.out.println("종목 추가: " + stocks);

        System.out.println("첫 번째 종목: " + stocks.get(0));

        // 기존 데이터를 변경하며 리스트의 크기는 유지
        stocks.set(2, "기아");
        System.out.println("변경 후 종목: " + stocks);

        // 데이터 삭제 후 뒤에 있는 데이터의 인덱스가 앞으로 이동
        stocks.remove(1);
        System.out.println("삭제 후 종목: " + stocks);

        // size()를 사용하여 현재 저장된 데이터 개수 확인
        System.out.println("총 보유 종목 수: " + stocks.size() + "개");

        // 특정 데이터의 존재 여부를 boolean 타입으로 반환
        System.out.println("삼성전자 보유 여부: " + stocks.contains("삼성전자"));
        System.out.println("하이닉스 보유 여부: " + stocks.contains("하이닉스"));

        // 한 번만 출력하기 위해 반복문 외부에 작성
        System.out.println("전체 보유 종목");

        // size()로 반복 범위를 설정하고 get()으로 개별 데이터 조회
        for (int i = 0; i < stocks.size(); i++){
            System.out.println(i+1 + "번 종목: " + stocks.get(i));
        }

        // 리스트 내부의 모든 데이터를 삭제
        stocks.clear();
        // 리스트가 비어 있으면 true, 데이터가 존재하면 false 반환
        System.out.println("전체 삭제 후: " + stocks);
        System.out.println("총 보유 종목 수: " + stocks.size() + "개");

        // 리스트가 비어 있으면 true, 데이터가 존재하면 false 반환
        System.out.println("보유 종목이 비어 있는가: " + stocks.isEmpty());
    }
}
