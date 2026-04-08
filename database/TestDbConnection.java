import java.sql.*;

public class TestDbConnection {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/pinda_tms?useUnicode=true&characterEncoding=utf8&zeroDateTimeBehavior=convertToNull&useSSL=false&serverTimezone=GMT%2B8";
        String username = "root";
        String password = "123456";
        
        try {
            // 加载MySQL驱动
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            System.out.println("正在连接数据库...");
            Connection connection = DriverManager.getConnection(url, username, password);
            
            if (connection != null) {
                System.out.println("✅ 数据库连接成功！");
                
                // 获取数据库元数据
                DatabaseMetaData metaData = connection.getMetaData();
                System.out.println("数据库名称: " + metaData.getDatabaseProductName());
                System.out.println("数据库版本: " + metaData.getDatabaseProductVersion());
                
                // 查看所有表
                System.out.println("\n📋 数据库中的表:");
                ResultSet tables = metaData.getTables("pinda_tms", null, "%", new String[]{"TABLE"});
                int tableCount = 0;
                while (tables.next()) {
                    String tableName = tables.getString("TABLE_NAME");
                    String tableComment = tables.getString("REMARKS");
                    System.out.println("  - " + tableName + " (" + tableComment + ")");
                    tableCount++;
                }
                System.out.println("总共有 " + tableCount + " 个表");
                
                // 测试查询
                System.out.println("\n🔍 测试查询:");
                Statement stmt = connection.createStatement();
                
                // 查询test_connection表
                try {
                    ResultSet rs = stmt.executeQuery("SELECT * FROM test_connection");
                    System.out.println("test_connection表数据:");
                    while (rs.next()) {
                        System.out.println("  ID: " + rs.getInt("id") + 
                                        ", 名称: " + rs.getString("name") + 
                                        ", 状态: " + rs.getString("status"));
                    }
                } catch (SQLException e) {
                    System.out.println("❌ test_connection表不存在或查询失败: " + e.getMessage());
                }
                
                // 查询sys_user表
                try {
                    ResultSet rs = stmt.executeQuery("SELECT * FROM sys_user");
                    System.out.println("sys_user表数据:");
                    while (rs.next()) {
                        System.out.println("  ID: " + rs.getInt("id") + 
                                        ", 用户名: " + rs.getString("username") + 
                                        ", 昵称: " + rs.getString("nickname"));
                    }
                } catch (SQLException e) {
                    System.out.println("❌ sys_user表不存在或查询失败: " + e.getMessage());
                }
                
                // 查询tms_order表
                try {
                    ResultSet rs = stmt.executeQuery("SELECT * FROM tms_order");
                    System.out.println("tms_order表数据:");
                    while (rs.next()) {
                        System.out.println("  ID: " + rs.getInt("id") + 
                                        ", 订单号: " + rs.getString("order_no") + 
                                        ", 客户: " + rs.getString("customer_name") + 
                                        ", 状态: " + rs.getString("status"));
                    }
                } catch (SQLException e) {
                    System.out.println("❌ tms_order表不存在或查询失败: " + e.getMessage());
                }
                
                connection.close();
                System.out.println("\n✅ 数据库连接测试完成！");
                
            } else {
                System.out.println("❌ 数据库连接失败！");
            }
            
        } catch (ClassNotFoundException e) {
            System.out.println("❌ MySQL驱动未找到: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("❌ 数据库连接错误: " + e.getMessage());
            
            // 如果是数据库不存在的错误，尝试创建数据库
            if (e.getErrorCode() == 1049) {
                System.out.println("\n🔄 数据库pinda_tms不存在，尝试创建...");
                try {
                    String createDbUrl = "jdbc:mysql://localhost:3306?useUnicode=true&characterEncoding=utf8&zeroDateTimeBehavior=convertToNull&useSSL=false&serverTimezone=GMT%2B8";
                    Connection rootConnection = DriverManager.getConnection(createDbUrl, username, password);
                    Statement rootStmt = rootConnection.createStatement();
                    
                    // 创建数据库
                    rootStmt.execute("CREATE DATABASE IF NOT EXISTS pinda_tms DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci");
                    System.out.println("✅ 数据库pinda_tms创建成功！");
                    
                    rootConnection.close();
                } catch (SQLException createError) {
                    System.out.println("❌ 创建数据库失败: " + createError.getMessage());
                }
            }
        }
    }
}
