//🔴 Question 3: Student Result Management
// एक Student नाम की Class बनाइए।

// Requirements:
// 1. name (String)
// 2. rollNo (int)
// 3. javaMarks (int)
// 4. dsaMarks (int)
// 5. mathMarks (int)
// Methods बनाइए:
// - totalMarks() – तीनों subjects के marks का total return करे।
// - percentage() – Percentage calculate करके return करे।
// - display() – Student की पूरी details print करे।
// दो Students के Objects बनाइए और उनकी details print कीजिए।

// class Student{
//     String name ;
//     int rollNo ;
//     int age ;
//     int javaMarks ;
//     int dsaMarks ;
//     int mathMarks ;

//     public int totalMarks (){
//         return javaMarks + dsaMarks + mathMarks ;
//     }
//     public double percentage (){
//         return totalMarks()/3.0 ;
//     }
//     public void display (){
//         System.out.println("Student name:"+name);
//         System.out.println("Student rollNo:"+rollNo);
//         System.out.println("Student age:"+age);
//         System.out.println("Total Marks:"+totalMarks());
//         System.out.println("Percentage:"+percentage());
//     }
// }

// public class mathod{
//     public static void main (String[]args){
//         Student s1 = new Student ();
//         s1.name ="Sundaram pandey";
//         s1.rollNo = 101 ;
//         s1.age = 26 ;
//         s1.javaMarks = 45 ;
//         s1.dsaMarks = 50 ;
//         s1.mathMarks = 60 ;
//         s1.display();
//         Student s2 = new Student ();
//         s2.name ="mahadev";
//         s2.rollNo = 102 ;
//         s2.age = 28 ;
//         s2.javaMarks = 55 ;
//         s2.dsaMarks = 60 ;
//         s2.mathMarks = 70 ;
//         s2.display();
//     }
// }



// method overloading is a feature in Java that allows a class to have more than one method with the same name, but different parameters (either in number, type, or both). This allows methods to perform similar functions but with different inputs.



// class student{
//     int age;
//     String name;
//      public int sum(int a, int b){
//       return  a+b;
//     }
//     public void display(){
//         System.out.println("Hello I am Fuction...");
//     }
// }

// public class day18{
//     // public static int sum(int a, int b){
//     //   return  a+b;
//     // }
//     public static void main(String[] args) {
//         student s1=new student();
//         int result1= s1.sum(123,345);
//         System.out.println(result1);
//         s1.display();
//         s1.name="Aman";
//         s1.age=23;

//         System.out.println((s1.name));
//         System.out.println((s1.age));

//         student s2=new student();
//         s2.name="Rupesh";
//         s2.display();


//         // int result=sum(121,131);
//         // System.out.println(result);
//     }
// }


   //// my practice code for class and object ////

//QUESTION TYPE: 1 ??

// 🟢 Question 1: Employee Management
// एक Employee नाम की Class बनाइए।
// Requirements:
// 1. name (String)
// 2. age (int)
// 3. salary (double)
// 4. display() नाम का method बनाइए, जो सभी details print करे।
// 5. दो Objects बनाइए (e1 और e2)।
// 6. दोनों Employees की अलग-अलग details print कीजिए।


// class Employee{
//     String name ;
//     int age ;
//     double salary ;
//     public void display(){
//         System.out.println("Name: " + name);
//         System.out.println("Age: " + age);
//         System.out.println("Salary: " + salary);
//     }
// }

// public class day18 {
//     public static void main (String[]args){
//         Employee e1 =new Employee();
//         e1.name="Sundaram Pandey";
//         e1.age = 26 ;
//         e1.salary = 25000.00 ;
//         e1.display();

//         Employee e2 = new Employee();
//         e2.name = "mahadev";
//         e2.age = 30 ;
//         e2.salary = 35000.20 ;
//         e2.display();

//     }
// }


// QUESTION TYPE: 2 ??
//🔴 Question 2: Student Result Management
// एक Student नाम की Class बनाइए।

// Requirements:
// 1. name (String)
// 2. rollNo (int)
// 3. javaMarks (int)
// 4. dsaMarks (int)
// 5. mathMarks (int)
// Methods बनाइए:
// - totalMarks() – तीनों subjects के marks का total return करे।
// - percentage() – Percentage calculate करके return करे।
// - display() – Student की पूरी details print करे।
// दो Students के Objects बनाइए और उनकी details print कीजिए।

// class Student{
//     String name ;
//     int rollNo ;
//     int age ;
//     int javaMarks ;
//     int dsaMarks ;
//     int mathMarks ;

//     public int totalMarks (){
//         return javaMarks + dsaMarks + mathMarks ;
//     }
//     public double percentage (){
//         return totalMarks()/3.0 ;
//     }
//     public void display (){
//         System.out.println("Student name:"+name);
//         System.out.println("Student rollNo:"+rollNo);
//         System.out.println("Student age:"+age);
//         System.out.println("Total Marks:"+totalMarks());
//         System.out.println("Percentage:"+percentage());
//     }
// }

// public class day18{
//     public static void main (String[]args){
//         Student s1 = new Student ();
//         s1.name ="Sundaram pandey";
//         s1.rollNo = 101 ;
//         s1.age = 26 ;
//         s1.javaMarks = 45 ;
//         s1.dsaMarks = 50 ;
//         s1.mathMarks = 60 ;
//         s1.display();

//         Student s2 = new Student ();
//         s2.name ="mahadev";
//         s2.rollNo = 102 ;
//         s2.age = 28 ;
//         s2.javaMarks = 55 ;
//         s2.dsaMarks = 60 ;
//         s2.mathMarks = 70 ;
//         s2.display();
//     }
// }


// //🟡 Question 3: Calculator
// एक Calculator नाम की Class बनाइए।

// Requirements:
// 1. add(int a, int b) – Addition करे।
// 2. subtract(int a, int b) – Subtraction करे।
// 3. multiply(int a, int b) – Multiplication करे।
// 4. divide(int a, int b) – Division करे।
// 5. सभी methods में return का इस्तेमाल कीजिए।
// 6. Object बनाकर सभी methods को call कीजिए।


// class calculater{
//    public int add ( int a , int b){
//       return a+b;
//    }
//    public int subtract ( int a , int b){
//       return a-b;
//    }
//    public int multiply ( int a , int b){
//       return a*b;
//    }
//    public int divide ( int a , int b){
//       return a/b;
//    }
// }
// public class day18{
//    public static void main (String[]args){
//       calculater c1 = new calculater ();
//       int result1 = c1.add(12,21);
//       int result2 = c1.subtract(122,21);
//       int result3 = c1.multiply(12,21);
//       int result4 = c1.divide(22,11);
//       System.out.println("addition:"+result1);
//       System.out.println("subtraction:"+result2);
//       System.out.println("multiplication:"+result3);
//       System.out.println("division:"+result4);
//    }   
// }



// Method overloading example :-



// class Student{
//     int a;

//   public int sum(int a, int b){
//     return  a+b;
//   }
//   public  int sum(int a, int b, int c){
//     return a+b+c;
//   }

//   public void sum(){
//     System.out.println("I am Sum Function");
//   }

//   public double  sum(double  a, double  b){
//     return a+b;
//   }
  
// }

// public class day19 {

//     public static void main(String[] args) {
//     Student s1= new Student();
//     int a=10;
//     int b=20;
//     double result= s1.sum(a,b);
//     System.out.println(result);
        
//     }
// }
