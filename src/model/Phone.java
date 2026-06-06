package model;

public class Phone {
    private String number;

    public Phone(String number) {
        if (!number.matches("^(?:\\+?56)?\\s*(?:9)?\\s*[2-9]\\s*(?:\\d\\s*){7}$")){
            throw new IllegalArgumentException("Formato de telefono invalido");
        }
        this.number = number;

    }

    public String getNumber(){
        return number;
    }
}
