
import Interpreter.*;
public class Main {
    public static void main(String[] args) {
        Expression password = new PasswordExpression("Adolfo1945");

        Expression numberValidation = new NumberExpression(password);
        Expression lenghtValidation = new LenghtExpression(password);
        Expression capitalValidation = new CapitalExpression(password);

        System.out.println("The result of the number validation is: " + numberValidation.interpret());
        System.out.println("The result of the lenght validation is: " + lenghtValidation.interpret());
        System.out.println("The result of the capital letter validation is: " + capitalValidation.interpret());
        
    }
}
