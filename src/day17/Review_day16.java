package day17;

import java.util.ArrayList;

public class Review_day16 {
    public static void main(String[] args){

        ArrayList<String> stocks = new ArrayList<>();

        stocks.add("삼성전자");
        stocks.add("SK하이닉스");
        stocks.add("현대차");
        System.out.println("초기 보유 종목: " + stocks);

        stocks.add("LG전자");
        System.out.println("초기 보유 종목: " + stocks);

        stocks.set(2, "기아");
        System.out.println("초기 보유 종목: " + stocks);

        stocks.remove(0);
        System.out.println("초기 보유 종목: " + stocks);

        System.out.println("최종 보유 종목");

        for (int i = 0; i < stocks.size(); i++){

            System.out.println(i+1 + "번 종목: " + stocks.get(i));
        }

        System.out.println("전체 보유 좀목: " + stocks.size() + "개");
    }
}
