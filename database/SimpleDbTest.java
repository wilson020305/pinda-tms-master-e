import java.sql.*;

public class SimpleDbTest {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/pinda_tms?useUnicode=true&characterEncoding=utf8&zeroDateTimeBehavior=convertToNull&useSSL=false&serverTimezone=GMT%2B8";
        String username = "root";
        String password = "123456";
        
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            System.out.println("Connecting to database...");
            Connection connection = DriverManager.getConnection(url, username, password);
            
            if (connection != null) {
                System.out.println("SUCCESS: Database connection established!");
                
                DatabaseMetaData metaData = connection.getMetaData();
                System.out.println("Database: " + metaData.getDatabaseProductName());
                System.out.println("Version: " + metaData.getDatabaseProductVersion());
                
                // Test basic query
                Statement stmt = connection.createStatement();
                ResultSet rs = stmt.executeQuery("SELECT 1 as test_value");
                if (rs.next()) {
                    System.out.println("Test query result: " + rs.getInt("test_value"));
                }
                
                // Check if key tables exist
                String[] tables = {"pd_order", "pd_user", "pd_location", "pd_workflow", "pd_task"};
                for (String table : tables) {
                    try {
                        ResultSet tableCheck = stmt.executeQuery("SELECT COUNT(*) as count FROM " + table + " LIMIT 1");
                        if (tableCheck.next()) {
                            System.out.println("Table " + table + " exists and accessible");
                        }
                    } catch (SQLException e) {
                        System.out.println("Table " + table + " not found or not accessible: " + e.getMessage());
                    }
                }
                
                connection.close();
                System.out.println("Database connection test completed successfully!");
                
            } else {
                System.out.println("ERROR: Failed to establish database connection!");
            }
            
        } catch (ClassNotFoundException e) {
            System.out.println("ERROR: MySQL driver not found: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("ERROR: Database connection failed: " + e.getMessage());
            System.out.println("Error Code: " + e.getErrorCode());
            
            if (e.getErrorCode() == 1049) {
                System.out.println("Database 'pinda_tms' does not exist. Please create it first.");
            }
        }
    }
}
