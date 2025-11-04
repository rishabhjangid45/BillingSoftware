package validations;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegValidations {
    private Pattern name;
    private Pattern email;
    private Pattern pass;
    private Pattern phone_no;
    private Matcher matcher;

    String name_pattern = "^[a-zA-Z\\s]+$";
    String email_pattern = "^([a-zA-Z0-9_\\.-]+)@([\\da-zA-Z\\.-]+)\\.([a-zA-Z\\.]{2,6})$";
    String pass_pattern = "^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]{6,}$";

    String phone_no_pattern = "^\\d{10}$";

    public RegValidations(){
        name = Pattern.compile(name_pattern);
        email = Pattern.compile(email_pattern);
        pass = Pattern.compile(pass_pattern);
        phone_no = Pattern.compile(phone_no_pattern);

    }

    public boolean nameValidation(String name1){
        matcher = name.matcher(name1);
        return matcher.matches();
    }
    public boolean emailValidation(String email1){
        matcher = email.matcher(email1);
        return matcher.matches();
    }
    public boolean phoneValidation(String phone1){
        matcher = phone_no.matcher(phone1);
        return matcher.matches();
    }
    public boolean passValidation(String pass1){
        matcher = pass.matcher(pass1);
        return matcher.matches();
    }
}
