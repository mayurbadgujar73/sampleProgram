package SamplePrograms.Java17Features;

public class SwitchCaseImprovement {
    //below code represents how we used to deal with switch case before java 17
    public static void main(String[] args) {
        System.out.println("before java 17 :" + beforeJava17SwitchStatement(2));
        System.out.println("java 17 : " + java17SwitchStatement(2));
        System.out.println("parameter as object :" +parameterAsObject(9.5));//also called pattern matching
    }

    static String beforeJava17SwitchStatement(int num) {
        String result;
        switch (num) {
            case 1:
                result = "One";
                break;
            case 2:
                result = "two";
                break;
            default:
                result = "Unknown";
                break;
        }
        return result;
    }

        // after java 17 - improvement done in switch case

        static String java17SwitchStatement(int num1){
            String res = switch (num1) {
                case 1 -> "One";
                case 2 -> "two";
                default -> "Unknown";
            };
            return res;
        }

        static Object parameterAsObject(Object num2){
            return switch (num2) {
                case Integer i -> "integer object";
                case String s -> "String object";
                default -> "unknown object";
            };
        }
    }