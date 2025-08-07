package Lib;
import Lib.Discount.*;
import java.util.ArrayList;

/**
 * คลาสสำหรับจัดการโปรโมชันและคำนวณราคา
 */

public class PricingService {
    private record strategyRule(String sku, DiscountStrategy strategy) {}
    private final ArrayList<strategyRule> strategies = new ArrayList<>();
    private final DefaultPricingStrategy defaultStrategy = new DefaultPricingStrategy();

    /**
     * ลงทะเบียนกลยุทธ์ส่วนลดสำหรับสินค้า SKU ที่กำหนด
     * หากมีโปรโมชั่นสำหรับ SKU นี้อยู่แล้ว จะถูกแทนที่ด้วยอันใหม่
     * @param sku รหัสสินค้าที่ต้องการผูกกับโปรโมชั่น
     * @param strategy กลยุทธ์ส่วนลดที่จะใช้
     */

     public void addStrategy(String sku, DiscountStrategy strategy) {
        strategyRule ruleToRemove = null;
        for (strategyRule rule : strategies) {
            if (rule.sku().equals(sku)) {
                ruleToRemove = rule;
                break;
            }
        }
        if (ruleToRemove != null) {
            strategies.remove(ruleToRemove);
        }
        strategies.add(new strategyRule(sku, strategy));
     }

     /**
      * คำนวณราคาสุทธิของสินค้า 1 รายการโดยใช้กลยุทธ์ที่เหมาะสม
      @param item รายการสินค้าที่ต้องการคำนวณราคา
      @return ราคาสุทธิหลังหักส่วนลด
      */
    public double calculateItemPrice(CartItem item) {
        String sku = item.getProduct().getProductId();
        for (strategyRule rule : strategies) {
            if (rule.sku().equals(sku)) {
                return rule.strategy().calculateItemPrice(item);
            }
        }
        return defaultStrategy.calculateItemPrice(item);
    }   
    
    

    
    
}
