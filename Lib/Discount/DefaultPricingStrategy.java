package Lib.Discount;
import Lib.*;

/**
 * กลยุทธ์การคิดราคาแบบปกติ (ไม่มีส่วนลด)
 */
public class DefaultPricingStrategy implements DiscountStrategy {
    @Override
    public double calculateItemPrice(CartItem item) {
        return item.getProduct().getPrice() * item.getQuantity();
    }
    
}
