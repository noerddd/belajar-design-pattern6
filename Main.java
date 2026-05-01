public class Main {
    public static void main(String[] args){
	    OrderCreationMediator orderCreationMediator = new OrderCreationMediatorImpl(new OrderCreationUseCase(), new InvoiceCreationUseCase(), new StockUpdaterUseCase());
	    orderCreationMediator.execute();
    }
}