class StudentGrade 
{
    public static void main(String[] args)
    {
        int sub1 = 85;
        int sub2 = 90;
        int sub3 = 80;

        int total = sub1 + sub2 + sub3;
        double average = total / 3.0;
        double percentage = (total / 300.0) * 100;

        System.out.println("Total = " + total);
        System.out.println("Average = " + average);
        System.out.println("Percentage = " + percentage + "%");

        if (percentage >= 90) 
        {
            System.out.println("Grade = A+");
        }
        else if (percentage >= 80) 
        {
            System.out.println("Grade = A");
        }
        else if (percentage >= 70) 
        {
            System.out.println("Grade = B");
        }
        else if (percentage >= 60)
        {
            System.out.println("Grade = C");
        }
        else if (percentage >= 35)
        {
            System.out.println("Grade = D");
        }
        else 
        {
            System.out.println("Fail");
        }
    }
}