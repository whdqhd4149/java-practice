package day17;

/*
    날짜: 2026-12-08 화요일
    주제: HashMap을 이용한 종목별 보유 수량 관리

    [개념]
    - Key와 Value를 한 쌍으로 저장
    - put()을 이용한 데이터 추가 및 수정
    - get()을 이용한 데이터 조회
    - remove()를 이용한 데이터 삭제
    - containsKey()를 이용한 존재 여부 확인
    - keySet()을 이용한 전체 Key 조회
    - values()를 이용한 전체 Value 조회
    - 향상된 for문을 이용한 데이터 순회 및 누적 계산

    [주의사항]
    - Key는 중복될 수 없다
    - Value는 중복될 수 있다
    - 데이터의 저장 및 춫력 순서를 보장하지 않는다
    - 존재하지 않는 Key를 get()으로 조회하면 null을 반환한다
    - 누적 변수는 반복문 밖에서 선언하고 초기화한다
 */

import java.util.HashMap;

public class StockMap {
    public static void main(String[] args){

        // Key는 종목명(String), Value는 보유 수량(Integer)
        // 컬렉션의 제네릭에는 기본 자료형 대신 참조 자료형을 사용한다
        HashMap<String, Integer> stocks = new HashMap<>();

        // put(): Key와 Value를 한 쌍으로 저장
        stocks.put("삼성전자", 10);
        stocks.put("SK하이닉스", 5);
        stocks.put("현대차", 20);

        System.out.println("초기 보유 종목: " + stocks);

        // get(): Key를 이용해 해당 Value를 조회
        System.out.println("삼성전자 보유 수량: " + stocks.get("삼성전자") + "주");

        // containsKey(): Key의 존재 여부를 boolean으로 반환
        System.out.println("삼성전자 보유 여부: " + stocks.containsKey("삼성전자"));

        // 존재하지 않는 Key로 put()을 하면 데이터 추가
        stocks.put("LG전자", 15);

        // 이미 존재하는 Key로 put()을 하면 기존 Value 수정
        stocks.put("삼성전자", 30);

        // remove(): 해당 Key와 Value를 함께 삭제
        stocks.remove("현대차");

        System.out.println("현대차 보유 여부; " + stocks.containsKey("현대차"));
        System.out.println("최종 보유 종목: " + stocks);

        // size(): 저장된 Key-Value 쌍의 개수 반환
        System.out.println("전체 보유 종목: " + stocks.size() + "개");

        System.out.println("==== 종목별 보유 현황 ====");

        System.out.println("보유 수량 조회: " + stocks.get("현대차"));
        System.out.println("현대차 보유 여부: " + stocks.containsKey("현대차"));

        // keySet(): 모든 Key를 가져온다
        // 향상된 for문을 이용해 종목명을 하나씩 name에 저장한다
        for (String name: stocks.keySet()){

            // 현재 종목명(Key)을 이용해 보유 수량(Value)을 조회
            System.out.println(name + ": " + stocks.get(name) + "주");
        }

        // 누적된 값을 유지하기 위해 반복문 밖에서 선언 및 초기화
        int totalQuantity = 0;

        // values(): 모든 Value를 가져온다
        // 향상된 for문을 이용해 보유 수량을 하나씩 가져온다
        for (int quantity : stocks.values()){

            // 기존 누적 수량에 현재 보유 수량을 더한다
            totalQuantity += quantity;
        }

        // 모든 반복이 종료된 후 최종 누적 수량 출력
        System.out.println("전체 보유 수량: " + totalQuantity + "주");
    }
}
