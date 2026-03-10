package AbstractPackage;

public class LeapYear {
    public static void main(String[] args) {
        int LeapYear = 2024;
          boolean isLeapYear = false;
        if ((LeapYear % 4 == 0 && LeapYear % 100 != 0) || (LeapYear % 400 == 0)) {
            isLeapYear = true;
        }
        if(isLeapYear == true){
            System.out.println(LeapYear + " is year is leap Year");
        }
        else {
            System.out.println(LeapYear + "is year is not leap Year");
        }
    }
}
