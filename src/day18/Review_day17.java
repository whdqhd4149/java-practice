package day18;

/*
    날짜: 2026-12-09 수요일
    주제: Day 17 복습 - HashMap

    [개념]
    - Key와 Value를 한 쌍으로 저장
    - Key는 중복을 허용하지 않지만 Value는 중복 가능
    - 동일한 Key로 데이터를 저장하면 기존 Value가 변경됨
    - 데이터의 저장 순서를 보장하지 않음

    [주의사항]
    - 데이터 조회시 get() 사용
    - 누적 합계 변수는 반복문 밖에서 선언
 */

import java.util.HashMap;

public class Review_day17 {
    public static void main(String[] args){

        // Key는 종목명(String), Value는 보유 수량(Integer)
        HashMap<String, Integer> stocks = new HashMap<>();

        // put(): Key와 Value를 한 쌍으로 저장
        stocks.put("삼성전자", 10);
        stocks.put("SK하이닉스", 5);
        stocks.put("현대차", 3);
        System.out.println("초기 보유 종목: " + stocks);

        // 동일한 Key를 사용하면 기존 Value가 변경됨
        //stocks.put("삼성전자", 15);
        System.out.println("삼성전자 수량 변경: " + stocks.get("삼성전자"));

        // get(): Key에 해당하는 Value 조회
        //stocks.put("SK하이닉스", 5);
        System.out.println("SK하이직스 보유 수량: " + stocks.get("SK하이닉스"));

        // containsKey(): 해당 Key의 존재 여부를 boolean으로 반환
        System.out.println("현대차 보유 여부: " + stocks.containsKey("현대차"));
        System.out.println("[보유 종목 현황]");

        // keySet(): 지정된 모든 Key를 가져옴
        // name에 종목명을 하나씩 저장하고 get(name)으로 수량 조회
        for (String name: stocks.keySet()){
            System.out.println(name + ": " + stocks.get(name) + "주");
        }

        // 반복문이 실행될 때마다 초기화되지 않도록 외부에 선언
        int totalQuantity = 0;

        // value(): 저장된 모든 Value를 가져옴
        // 각 종목의 보유 수량을 하나씩 가져와 누적
        for (int quantity: stocks.values()){
            totalQuantity += quantity;
        }

        // 반복문 종료 후 최종 누적 수량 출력
        System.out.println("전체 보유 수량: " + totalQuantity + "주");
    }
}
