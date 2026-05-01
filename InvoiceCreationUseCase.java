public class InvoiceCreationUseCase implements InvoiceCreation{
	@Override
	public void create(Ordering ordering){
		System.out.println("invoice from order " + ordering.getOrderNo() + " has been created");
	}
}