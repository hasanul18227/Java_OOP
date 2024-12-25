class EncapsulationExample {
    private String value = "This is your answer";
    public String getValue() {
    return "Compilation Error";
    }
    }
    public class MainClass {
    public static void main(String[] args) {
    EncapsulationExample obj = new EncapsulationExample();
    System.out.println(obj.getValue());
    
       }
    }