package day21;

/*
    날짜: 2026-12-13 일요일
    주제: Java 종합 실습 - 보유 종목 관리

    [개념]
    - HashMap(Key-Value 구조)
    - 제네릭(Generic)
    - 향상된 for문(Enhanced for Loop)
    - 예외 처리(Exception Handling)

    [주의사항]
    - 종목명은 Key, 보유 수량은 Value로 관리한다.
    - 동일한 종목을 추가하면 기존 수량에 합산한다.
    - 보유 수량은 음수가 될 수 없다.
    - 존재하지 않는 종목은 매도할 수 없다.
 */

import java.util.HashMap;

public class StockManagement {

    private HashMap<String, Integer> stocks = new HashMap<>();

    void buyStock(String name, int quantity){
        if (quantity <= 0){
            throw new IllegalArgumentException("매수 수량은 0보다 커야 합니다.");
        }else if (stocks.containsKey(name)){

            int currentQuantity = stocks.get(name);
            int newQuantity = currentQuantity + quantity;
            stocks.put(name, newQuantity);
            // stocks.put(name, stocks.get(name) + quantity);

        }else{
            stocks.put(name, quantity);
        }
    }

    void sellStock(String name, int quantity){
        if (quantity <= 0){
            throw new IllegalArgumentException("매도 수량은 0보다 커야 합니다.");
        }else if (!stocks.containsKey(name)){
            throw new IllegalArgumentException("보유하지 않은 종목입니다.");
        }else if (quantity > stocks.get(name)) {
            throw new IllegalArgumentException("보유 수량이 부족합니다.");
        }else{
            int currentQuantity = stocks.get(name);
            int newQuantity = currentQuantity - quantity;

            if (newQuantity == 0){
                stocks.remove(name);
            }else{
                stocks.put(name, newQuantity);
            }
        }
    }

    void displayStocks(){
        for (String name : stocks.keySet()){
            System.out.println("종목명: " + name + ", 보유 수량: " + stocks.get(name) + "주");
        }
    }



    int getTotalQuantity(){

        int totalQuantity = 0;

        for (int quantity : stocks.values()){
            totalQuantity += quantity;
        }
        return totalQuantity;
    }

}
