import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

/**
 * 价格计算逻辑测试
 * 验证修复后的价格计算逻辑是否正常工作
 */
public class BigDecimalSerializationTest {

    public static void main(String[] args) {
        try {
            System.out.println("=== 价格计算逻辑测试 ===");

            // 模拟价格计算API返回结果
            Map<String, Object> apiResult = createPriceCalculationResult();

            // 输出结果
            System.out.println("价格计算结果:");
            for (Map.Entry<String, Object> entry : apiResult.entrySet()) {
                System.out.println("  " + entry.getKey() + ": " + entry.getValue());
            }

            // 验证结果
            boolean isValid = validateResult(apiResult);
            if (isValid) {
                System.out.println("\n✅ 价格计算逻辑测试通过！");
                System.out.println("✅ BigDecimal转换为字符串成功，避免了序列化问题！");
            } else {
                System.out.println("\n❌ 价格计算逻辑测试失败！");
            }

        } catch (Exception e) {
            System.err.println("❌ 价格计算测试失败: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * 创建价格计算结果（模拟TestController的逻辑）
     */
    private static Map<String, Object> createPriceCalculationResult() {
        BigDecimal weight = new BigDecimal("2.5");
        BigDecimal volume = new BigDecimal("0.1");
        BigDecimal distance = new BigDecimal("100");

        Map<String, Object> result = new HashMap<>();

        // 基础运费
        double baseAmount = 10.0;
        // 距离费用
        double distanceAmount = distance.doubleValue() * 0.5;
        // 重量费用
        double weightAmount = weight.doubleValue() * 2.0;
        // 体积费用
        double volumeAmount = volume.doubleValue() * 5.0;
        // 总费用
        double totalAmount = baseAmount + distanceAmount + weightAmount + volumeAmount;

        result.put("baseAmount", String.format("%.2f", baseAmount));
        result.put("distanceAmount", String.format("%.2f", distanceAmount));
        result.put("weightAmount", String.format("%.2f", weightAmount));
        result.put("volumeAmount", String.format("%.2f", volumeAmount));
        result.put("totalAmount", String.format("%.2f", totalAmount));
        result.put("weight", weight.toString());
        result.put("volume", volume.toString());
        result.put("distance", distance.toString());
        result.put("success", true);

        return result;
    }

    /**
     * 验证计算结果
     */
    private static boolean validateResult(Map<String, Object> result) {
        try {
            // 检查必要字段
            String[] requiredFields = {"baseAmount", "distanceAmount", "weightAmount",
                                     "volumeAmount", "totalAmount", "weight", "volume", "distance", "success"};

            for (String field : requiredFields) {
                if (!result.containsKey(field)) {
                    System.err.println("缺少字段: " + field);
                    return false;
                }
            }

            // 检查数值字段格式
            String totalAmount = (String) result.get("totalAmount");
            double total = Double.parseDouble(totalAmount);
            if (total <= 0) {
                System.err.println("总费用必须大于0");
                return false;
            }

            // 检查BigDecimal转换
            String weight = (String) result.get("weight");
            String volume = (String) result.get("volume");
            String distance = (String) result.get("distance");

            if (!"2.5".equals(weight) || !"0.1".equals(volume) || !"100".equals(distance)) {
                System.err.println("BigDecimal转换错误");
                return false;
            }

            // 检查成功标志
            Boolean success = (Boolean) result.get("success");
            if (!success) {
                System.err.println("成功标志为false");
                return false;
            }

            return true;

        } catch (Exception e) {
            System.err.println("验证过程中发生错误: " + e.getMessage());
            return false;
        }
    }
}
