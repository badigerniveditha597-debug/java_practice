import java.math.BigDecimal;

public class CommissionPercentage {
    public static void main(String[] args) {
        BigDecimal commissionPercentage = new BigDecimal("0.10"); // 10% commission
        BigDecimal saleAmount = new BigDecimal("500.00"); // Sale amount
        BigDecimal commissionAmount = saleAmount.multiply(commissionPercentage);
        System.out.println("The commission amount is: " + commissionAmount);
    }

}
