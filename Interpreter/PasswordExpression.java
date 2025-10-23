package Interpreter;

public class PasswordExpression implements Expression {
    private String password;

    public PasswordExpression(String password){
        this.password = password;
    }

    @Override
    public String interpret() {
        return password;
    }
}
