import java.math.BigDecimal;

public class OrderCreationUseCase implements OrderCreation{
	@Override
	public Ordering createOrder(){
		Ordering ordering = new Ordering();
		ordering.setCustomer("messi");
		ordering.setPrice(BigDecimal.ONE);
		ordering.setProduct("bola");
		ordering.setSeller("ronaldo");
		ordering.setTotalItem(5);
		ordering.setOrderNo("xxx-001");
		System.out.println("successfully created order " + ordering.getOrderNo());
		return ordering;
	}
}