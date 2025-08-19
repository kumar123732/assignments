package assessments;

public class Gst {
    public static void main(String[]args){
        float pen=15f;
        float pencil=10.5f;
        float eraser=5.00f;
        //sum of the total
        float sum=pen+pencil+eraser;
        //adding percentage of the bill
        double percentage=18;
        double result=sum+(sum+percentage/100);
        double total=sum;
        //print result
        System.out.println("sum of the items :"+sum);
        System.out.println("After adding 18% of gst is ="+result);
        System.out.println("Total="+total);
    }
}


