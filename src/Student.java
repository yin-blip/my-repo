public class Student {
    // 成员属性（与数据库表students的字段一一对应）
    private Integer id;          // 学生ID
    private String name;         // 姓名
    private String gender;       // 性别
    private String clazz;        // 班级（避免与Java关键字class重名，命名为clazz）
    private Double mathScore;    // 高数成绩
    private Double javaScore;    // Java成绩

    // 无参构造方法（用于对象实例化）
    public Student() {
    }

    // 全参构造方法（用于快速初始化对象）
    public Student(Integer id, String name, String gender, String clazz, Double mathScore, Double javaScore) {
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.clazz = clazz;
        this.mathScore = mathScore;
        this.javaScore = javaScore;
    }

    // id的set和get方法
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }

    // name的set和get方法
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    // gender的set和get方法
    public String getGender() {
        return gender;
    }
    public void setGender(String gender) {
        this.gender = gender;
    }

    // clazz的set和get方法
    public String getClazz() {
        return clazz;
    }
    public void setClazz(String clazz) {
        this.clazz = clazz;
    }

    // mathScore的set和get方法
    public Double getMathScore() {
        return mathScore;
    }
    public void setMathScore(Double mathScore) {
        this.mathScore = mathScore;
    }

    // javaScore的set和get方法
    public Double getJavaScore() {
        return javaScore;
    }
    public void setJavaScore(Double javaScore) {
        this.javaScore = javaScore;
    }

    // 可选：重写toString方法，方便打印学生信息
    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", gender='" + gender + '\'' +
                ", clazz='" + clazz + '\'' +
                ", mathScore=" + mathScore +
                ", javaScore=" + javaScore +
                '}';
    }
}