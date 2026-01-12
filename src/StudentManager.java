import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentManager {
    // 数据库连接配置（与之前保持一致）
    private static final String URL = "jdbc:mysql://localhost:3306/student_management?useSSL=false&serverTimezone=UTC&characterEncoding=utf8";
    private static final String USER = "root";
    private static final String PASSWORD = "123456";

    /**
     * 1. 添加学生信息到数据库
     * @param student 待添加的Student对象
     * @return 操作结果（成功/失败）
     */
    public boolean addStudent(Student student) {
        String sql = "INSERT INTO students(name, gender, class, math_score, java_score) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // 给SQL参数赋值
            pstmt.setString(1, student.getName());
            pstmt.setString(2, student.getGender());
            pstmt.setString(3, student.getClazz()); // 注意数据库字段是class
            pstmt.setDouble(4, student.getMathScore());
            pstmt.setDouble(5, student.getJavaScore());

            // 执行插入，返回受影响行数
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * 2. 根据ID查询学生信息
     * @param id 学生ID
     * @return 对应的Student对象（无数据则返回null）
     */
    public Student queryStudentById(int id) {
        String sql = "SELECT * FROM students WHERE id = ?";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            // 解析结果集为Student对象
            if (rs.next()) {
                Student student = new Student();
                student.setId(rs.getInt("id"));
                student.setName(rs.getString("name"));
                student.setGender(rs.getString("gender"));
                student.setClazz(rs.getString("class"));
                student.setMathScore(rs.getDouble("math_score"));
                student.setJavaScore(rs.getDouble("java_score"));
                return student;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * 3. 显示所有学生信息
     * @return 所有学生的List集合
     */
    public List<Student> showAllStudents() {
        List<Student> studentList = new ArrayList<>();
        String sql = "SELECT * FROM students";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            // 遍历结果集，封装为Student对象并添加到集合
            while (rs.next()) {
                Student student = new Student();
                student.setId(rs.getInt("id"));
                student.setName(rs.getString("name"));
                student.setGender(rs.getString("gender"));
                student.setClazz(rs.getString("class"));
                student.setMathScore(rs.getDouble("math_score"));
                student.setJavaScore(rs.getDouble("java_score"));
                studentList.add(student);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return studentList;
    }

    /**
     * 4. 计算学生各科目平均分
     * @return 包含“科目-平均分”的数组（[0]高数平均分，[1]Java平均分）
     */
    public double[] calculateAverageScore() {
        double[] averages = new double[2];
        String sql = "SELECT AVG(math_score) AS math_avg, AVG(java_score) AS java_avg FROM students";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            if (rs.next()) {
                averages[0] = rs.getDouble("math_avg");
                averages[1] = rs.getDouble("java_avg");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return averages;
    }


    // 测试方法（可直接运行验证功能）
    public static void main(String[] args) {
        StudentManager manager = new StudentManager();

        // 测试1：添加学生
        Student newStudent = new Student(null, "林十二", "女", "软工2023-3班", 88.0, 92.5);
        boolean addResult = manager.addStudent(newStudent);
        System.out.println("添加学生结果：" + (addResult ? "成功" : "失败"));

        // 测试2：根据ID查询
        Student student = manager.queryStudentById(1);
        System.out.println("ID=1的学生信息：" + student);

        // 测试3：显示所有学生
        List<Student> allStudents = manager.showAllStudents();
        System.out.println("所有学生信息：");
        allStudents.forEach(System.out::println);

        // 测试4：计算平均分
        double[] averages = manager.calculateAverageScore();
        System.out.printf("高数平均分：%.2f，Java平均分：%.2f\n", averages[0], averages[1]);
    }
}