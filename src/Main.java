import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        Scanner scanner = new Scanner(System.in);
        String choice;

        // 命令行交互主循环
        while (true) {
            // 打印操作菜单
            System.out.println("\n===== 学生管理系统 =====");
            System.out.println("1. 添加学生信息");
            System.out.println("2. 根据ID查询学生");
            System.out.println("3. 显示所有学生信息");
            System.out.println("4. 计算各科平均分");
            System.out.println("5. 退出系统");
            System.out.print("请输入操作编号：");
            choice = scanner.nextLine();

            // 根据用户选择执行对应功能
            switch (choice) {
                case "1":
                    // 1. 添加学生
                    System.out.print("请输入姓名：");
                    String name = scanner.nextLine();
                    System.out.print("请输入性别：");
                    String gender = scanner.nextLine();
                    System.out.print("请输入班级：");
                    String clazz = scanner.nextLine();
                    System.out.print("请输入高数成绩：");
                    double mathScore = Double.parseDouble(scanner.nextLine());
                    System.out.print("请输入Java成绩：");
                    double javaScore = Double.parseDouble(scanner.nextLine());

                    Student student = new Student(null, name, gender, clazz, mathScore, javaScore);
                    boolean addResult = manager.addStudent(student);
                    System.out.println(addResult ? "添加成功！" : "添加失败！");
                    break;

                case "2":
                    // 2. 根据ID查询
                    System.out.print("请输入要查询的学生ID：");
                    int id = Integer.parseInt(scanner.nextLine());
                    Student queryStudent = manager.queryStudentById(id);
                    if (queryStudent != null) {
                        System.out.println("查询结果：" + queryStudent);
                    } else {
                        System.out.println("未找到该ID对应的学生！");
                    }
                    break;

                case "3":
                    // 3. 显示所有学生
                    List<Student> allStudents = manager.showAllStudents();
                    if (allStudents.isEmpty()) {
                        System.out.println("当前无学生信息！");
                    } else {
                        System.out.println("所有学生信息：");
                        allStudents.forEach(s -> System.out.println(s));
                    }
                    break;

                case "4":
                    // 4. 计算平均分
                    double[] averages = manager.calculateAverageScore();
                    System.out.printf("高数平均分：%.2f\nJava平均分：%.2f\n", averages[0], averages[1]);
                    break;

                case "5":
                    // 5. 退出系统
                    System.out.println("系统已退出！");
                    scanner.close();
                    return;

                default:
                    System.out.println("输入无效，请重新选择！");
            }
        }
    }
}