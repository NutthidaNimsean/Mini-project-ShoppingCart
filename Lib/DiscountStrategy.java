package Lib;

/**
 * Interface สำหรับกลยุทธ์การคำนวณสินค้า
 */

public interface DiscountStrategy {
    /**
     * คำนวณราคาสุทธิสำหรับ 1 รายการ
     * @param item รายการสินค้าในตะกร้า
     * @return ราคาสุทธิหลังใช้โปรโมชั่น
     */
    double calculateItemPrice(CartItem item);
    
}
