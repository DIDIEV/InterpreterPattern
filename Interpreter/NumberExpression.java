package Interpreter;


public class NumberExpression implements Expression {
    private Expression password;

    public NumberExpression(Expression password){
        this.password = password;
    }

    @Override
    public String interpret() {
        for(char character : password.interpret().toCharArray()){
            if(Character.isDigit(character)){
                return "Valid";
            }
        }
        return "Not Valid";
    }
}
