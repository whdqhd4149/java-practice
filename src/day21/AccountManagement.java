package day21;

/*
    날짜: 2026-12-13 일요일
    주제: Java 종합 실습 - 계좌 및 보유 종목 관리

    [개념]
    - 객체 생성(Instance Creation)
    - 다형성(Polymorphism)
    - 메서드 호출(Method Call)
    - 예외 처리(Exception Handling)
    - 컬렉션(Collection)

    [주의사항]
    - 객체를 생성한 후 메서드를 호출한다.
    - 예외 발생 이후에도 다른 기능을 테스트할 수 있도록 한다.
    - 실제 저장된 데이터와 출력 결과를 확인한다.
 */

public class AccountManagement {
    public static void main(String[] args){

        TradingAccount tradingAccount = new TradingAccount(1001, 5000000);

        System.out.println("계좌번호: " + tradingAccount.getAccountNumber());
        System.out.println("초기 잔액: " + tradingAccount.getBalance() + "원");

        //tradingAccount.deposit(1000000);
        try{
            tradingAccount.deposit(-100000);
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }

        //tradingAccount.withdraw(500000);
       try{
           tradingAccount.withdraw(-500000);
       }catch (IllegalArgumentException e){
           System.out.println(e.getMessage());
        }

       try {
           tradingAccount.withdraw(10000000);
       }catch (IllegalArgumentException e){
           System.out.println(e.getMessage());
       }




        //System.out.println("수수료 계산: " + tradingAccount.calculateFee(1000000) + "원");
        //System.out.println("수수료 계산: " + tradingAccount.calculateFee(10000000) + "원");
        try {
            tradingAccount.calculateFee(0);
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }


        System.out.println("최종 잔액: " + tradingAccount.getBalance() + "원");

        StockManagement stockManagement = new StockManagement();

        stockManagement.buyStock("삼성전자", 10);
        stockManagement.buyStock("SK하이닉스", 20);
        stockManagement.buyStock("현대차", 5);
        stockManagement.buyStock("삼성전자", 5);

        stockManagement.displayStocks();

        stockManagement.sellStock("삼성전자", 3);
        stockManagement.sellStock("현대차", 5);

        try{
            stockManagement.buyStock("삼성전자", -5);
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());

        }

        try {
            stockManagement.sellStock("삼성전자", -3);
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }

        try{
            stockManagement.sellStock("현대차", 3);
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }

        try {
            stockManagement.sellStock("삼성전자", 20);
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }


        stockManagement.displayStocks();
        System.out.println("전체 보유 수량: " + stockManagement.getTotalQuantity() + "주");

    }
}
