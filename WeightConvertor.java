import java.util.Scanner;
public class WeightConvertor{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double weight;
        double newWeight;
        int choice;
        System.out.println("Welcome! to weight conversion program");
        System.out.println("1: kgs to lbs");
        System.out.println("2: lbs to kgs");
        System.out.print("choose one option : ");
        choice = scanner.nextInt();

        if(choice==1){
            System.out.print("Enter your weight in kg: ");
            weight = scanner.nextDouble();
            newWeight = weight*2.20462;
            System.out.printf(" your weight in kg is %.2f kgs and your weight in pound is %.2f lbs",weight,newWeight);

        }
        else if(choice==2){
            System.out.println("Enter your weight in lbs: ");
            weight = scanner.nextDouble();
            newWeight = weight*0.453592;
            System.out.printf(" your weight in pound is : %.2f lbs and your weight in kgs is : %.2f kgs",weight,newWeight);
        }
        else{
            System.out.println("Invalid input");
        }
        scanner.close();
    }
}