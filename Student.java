public class Student {

    private int    id;
    private String name;
    private String rollNo;
    private String course;
    private int    marks;

    // Default constructor
    public Student() {}

    // Parameterized constructor (without id — for INSERT)
    public Student(String name, String rollNo, String course, int marks) {
        this.name   = name;
        this.rollNo = rollNo;
        this.course = course;
        this.marks  = marks;
    }

    // Full constructor (with id — for SELECT / UPDATE)
    public Student(int id, String name, String rollNo, String course, int marks) {
        this.id     = id;
        this.name   = name;
        this.rollNo = rollNo;
        this.course = course;
        this.marks  = marks;
    }

    // Getters
    public int    getId()     { return id;     }
    public String getName()   { return name;   }
    public String getRollNo() { return rollNo; }
    public String getCourse() { return course; }
    public int    getMarks()  { return marks;  }

    // Setters
    public void setId(int id)         { this.id     = id;     }
    public void setName(String name)  { this.name   = name;   }
    public void setRollNo(String r)   { this.rollNo = r;      }
    public void setCourse(String c)   { this.course = c;      }
    public void setMarks(int marks)   { this.marks  = marks;  }

    @Override
    public String toString() {
        return "Student{id=" + id + ", name='" + name + "', rollNo='" + rollNo +
               "', course='" + course + "', marks=" + marks + "}";
    }
}
