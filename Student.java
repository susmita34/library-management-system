public class Student extends Person  {
       private int id;
       private String course;
       private double marks;

       public Student(int id,String name,String course,double marks){
        super(name);
        this.id = id;
        this.course=course;
        this.marks=marks;

       }
       public int getId(){
        return id;

       }
       public String getName(){
        return name;
       }
       public double getMarks(){
        return marks;
       }
       public void setName(String name){
         this.name=name;
       }
       public void setMarks(double marks){
        if(marks>=0 && marks <=100){
          this.marks= marks;
        }
        else{
          throw new IllegalArgumentException("marks must be between 0 and 100");
        }
       }
       @Override 
       public void displayDetails(){
        System.out.println("id"+id);
        System.out.println("Name: " + name);
        System.out.println("Course: " + course);
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + getGrade());
        System.out.println("----------------------");
       }
       public String getGrade() {
        if (marks >= 90) return "A";
        else if (marks >= 75) return "B";
        else if (marks >= 60) return "C";
        else if (marks >= 40) return "D";
        else return "Fail";
    }

 
}
