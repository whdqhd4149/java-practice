package day19;

/*
    날짜: 2026-12-10 목요일
    주제: Day 18 복습 - HashSet

    [개념]
    - 중복된 데이터를 허용하지 않는다
    - 데이터의 순서를 보장하지 않는다
    - 인덱스를 통한 접근이 불가능하다

    [주요 메서드]
    - add(): 데이터 추가 및 성공 여부 반환
    - remove(): 데이터 삭제 및 성공 여부 반환
    - contains(): 데이터 존재 여부 확인
    - size(): 데이터 개수 반환
    - clear(): 전체 데이터 삭제
    - isEmpty(): 비어 있는지 확인

    [주의사항]
    - 중복 데이터 추가 시 false를 반환한다
    - 출력 순서가 달라도 정상이다
 */

import java.util.HashSet;

public class Review_day18 {
    public static void main(String[] args){

        // 문자열을 저장하는 HashSet 생성
        HashSet<String> stocks = new HashSet<>();

        // 초기 보유 종목 추가
        stocks.add("삼성전자");
        stocks.add("SK하이닉스");
        stocks.add("현대차");

        System.out.println("초기 보유 종목: " + stocks);

        // 중복 데이터 추가 시 false 반환
        System.out.println("삼성전자 추가 여부: " + stocks.add("삼성전자"));

        // 저장된 데이터 개수 확인
        System.out.println("보유 종목 개수: " + stocks.size());

        // 데이터 변경 없이 존재 여부 확인
        System.out.println("현대차 보유 여부: " + stocks.contains("현대차"));

        // 실제 데이터를 삭제하고 성공 여부 반환
        System.out.println("SK하이닉스 삭제 여부: " + stocks.remove("SK하이닉스"));

        // 향상된 for문을 사용하여 전체 데이터 순회
        System.out.println("[현재 보유 종목]");
        for (String stock : stocks){
            System.out.println(stock);
        }

        // 전체 데이터 삭제
        // clear()는 반환형이 void이므로 별도로 실행
        stocks.clear();

        System.out.println("전체 삭제 후 보유 종목: " + stocks);

        // HashSet이 비어 있는지 확인
        System.out.println("비어 있는지: " + stocks.isEmpty());
    }
}
