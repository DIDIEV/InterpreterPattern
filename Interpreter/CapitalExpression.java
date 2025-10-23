package Interpreter;

public class CapitalExpression implements Expression {
    Expression password;
    public CapitalExpression(Expression password){
        this.password = password;
    }
    
    @Override
    public String interpret() {
        for(char character : password.interpret().toCharArray()){
            if(Character.isUpperCase(character)){

                return "Valid";
            }
        }
        return "Not valid";
    }
}
