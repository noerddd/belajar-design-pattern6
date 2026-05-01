public class OrderCreationMediatorImpl implements OrderCreationMediator{
	private final OrderCreation orderCreation;
	private final InvoiceCreation invoiceCreation;
	private final StockUpdater stockUpdater;

	OrderCreationMediatorImpl(OrderCreation orderCreation, InvoiceCreation invoiceCreation, StockUpdater stockUpdater){
		this.orderCreation = orderCreation;
		this.invoiceCreation = invoiceCreation;
		this.stockUpdater = stockUpdater;
	}

	@Override
	public void execute(){
		Ordering order = orderCreation.createOrder();
		invoiceCreation.create(order);
		stockUpdater.update(order);
	}
}