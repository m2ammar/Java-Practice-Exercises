import java.util.Scanner;

public class Practice2{

      public static void TakeInput(int[] student){
        Scanner sc= new Scanner(System.in);

        for(int i=0; i< student.length; i++){
            System.out.println("Enter your marks");
            student[i]=sc.nextInt();
        }
    }
    public static void GradeCal(int[] student){
          int max=student[0];
          int min=student[0];
          int sum=0;
          double average=0;
          int countPass=0;
          int countFail=0;


          for(int i=0; i< student.length; i++){
            if(max<student[i]) max=student[i];
            if(min>student[i]) min=student[i];
            sum+=student[i];

            if(student[i]>=50){
                countPass++;
            }else{
                countFail++;
            }
              if(student[i]>=90 && student[i]<=100){
                  System.out.println("Student "+(i+1)+": A");
              }else if(student[i]>=80 && student[i]<=89){
                  System.out.println("Student "+(i+1)+": B");
              }else if(student[i]>=70 && student[i]<=79){
                  System.out.println("Student "+(i+1)+": C");
              }else if(student[i]>=60 && student[i]<=69){
                  System.out.println("Student "+(i+1)+": D");
              }else{
                  System.out.println("Student "+(i+1)+": F");
              }
          }average= (double) sum/student.length;

        System.out.println("Highest Marks: "+max);
        System.out.println("Lowest Marks: "+min);
        System.out.println("Average marks: "+average);
        System.out.println("Total Passed: "+countPass);
        System.out.println("Total Fail: "+countFail);


    }
    public static void main(String[] args){
        int[] marks=new int[8];
        TakeInput(marks);
        GradeCal(marks);

    }
}