package day18;

/*
    날짜: 2026-12-09 수요일
    주제: HashSet 기본 사용법

    [개념]
    - 중복 데이터를 허용하지 않는 컬렉션
    - 데이터 저장 순서를 보장하지 않음
    - 인덱스가 없어 개별 데이터에 인덱스로 접근할 수 없음

    [주의사항]
    - 중복 데이터를 추가해도 기존 데이터는 유지됨
    - 향상된 for문을 통해 데이터를 하나씩 가져올 수 있음
 */

import java.util.HashSet;

public class StockSet {
    public static void main(String[] args){

        // 문자열을 저장하는 HashSet 객체 생성
        HashSet<String> stocks = new HashSet<>();

        // add(): 관심 종목 추가
        stocks.add("삼성전자");
        stocks.add("SK하이닉스");
        stocks.add("현대차");
        System.out.println("초기 관심 종목: " + stocks);

        // 이미 존재하는 데이터는 중복 저장되지 않음
        stocks.add("삼성전자");
        System.out.println("중복 추가 후: " + stocks);

        // size(): 저장된 데이터 개수 반환
        System.out.println("전체 관심 종목 개수: " + stocks.size() + "개");

        // contains(): 해당 데이터의 존재 여부를 boolean으로 반환
        System.out.println("삼성전자 등록 여부: " + stocks.contains("삼성전자"));

        // remove(): 지정한 데이터 삭제
        stocks.remove("현대차");
        System.out.println("[최종 관심 종목]");

        // stocks에 저장된 종목을 하나씩 name에 담아 출력
        // HashSet은 인덱스가 없으므로 향상된 for문 사용
        for (String name : stocks){
            System.out.println(name);
        }
    }
}