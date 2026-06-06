package model;

/**
 * Clase encargada de la validacion del correo electronico ingresado
 */


public class EMAIL {
    private String Email;

    /**
     *
     * @param email
     */

    public EMAIL(String email) {
        if (!email.matches("^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,3}$")){
            throw new IllegalArgumentException("Formato de Email invalido");
        }
        Email = email;
    }


    public String getNumber(){
        return Email;
    }

    /**
     *
     * @return
     */

    @Override
    public String toString(){
        return " " + Email;
    }
}
