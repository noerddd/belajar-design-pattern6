public class StockUpdaterUseCase implements StockUpdater{
	@Override
	public void update(Ordering ordering){
		System.out.println("stock of product " + ordering.getProduct() + " from order " + ordering.getOrderNo() +
				" has been updated " + ordering.getTotalItem() + " unit");
	}
}