import java.sql.*;

public class  DatabaseConnection{
    // 数据库连接配置（需替换为你的MySQL实际信息）
    private static final String URL = "jdbc:mysql://localhost:3306/student_management?useSSL=false&serverTimezone=UTC&characterEncoding=utf8";
    private static final String USER = "root"; // 你的MySQL用户名
    private static final String PASSWORD = "123456"; // 你的MySQL密码

    public static void main(String[] args) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            // 1. 加载驱动（MySQL 8.0+ 可省略此步骤，驱动会自动加载）
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. 建立数据库连接
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("数据库连接成功！");

            // 3. 执行SQL查询（示例：查询所有学生信息）
            String sql = "SELECT * FROM students";
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery(); // 执行查询，返回结果集

            // 4. 处理查询结果
            System.out.println("学生信息列表：");
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String gender = rs.getString("gender");
                String clazz = rs.getString("class"); // 注意：class是SQL关键字，用别名或直接取
                double mathScore = rs.getDouble("math_score");
                double javaScore = rs.getDouble("java_score");

                System.out.printf("ID：%d，姓名：%s，性别：%s，班级：%s，高数：%.2f，Java：%.2f\n",
                        id, name, gender, clazz, mathScore, javaScore);
            }

        } catch (ClassNotFoundException e) {
            System.out.println("驱动加载失败：" + e.getMessage());
        } catch (SQLException e) {
            System.out.println("数据库操作异常：" + e.getMessage());
        } finally {
            // 5. 关闭资源（避免内存泄漏）
            try {
                if (rs != null) rs.close();
                if (pstmt != null) pstmt.close();
                if (conn != null) conn.close();
                System.out.println("资源已关闭");
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}