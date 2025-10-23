package Interpreter;

public class LenghtExpression implements Expression{
    private Expression password;
    public boolean valid = false;

    public LenghtExpression(Expression password){
        this.password = password;
    }

    @Override
    public String interpret() {

        String validation = password.interpret();
        
        if(validation.length() >= 8){
            this.valid = true;
            return "Valid";
        }else{
            return "Not valid";
        }
    }
}
