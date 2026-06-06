package model;

/**
 * Clase encargada de gestionar los datos del cliente
 * Esta clase hereda (da) parametros a la clase Employee
 */

public class Person {
    private String name;
    private RUT RUT;
    private EMAIL Email;
    private Phone phoneNumber;
    private Address address;

    /**
     *
     * @param name            nombre para la persona ya sea cliente o trabajador del recinto
     * @param RUT             RUT(Rol unico tributario) numero de identificacion usado en Chile
     * @param email           Direccion de correo electronçico del cliente
     * @param phoneNumber     Numero de telefono del cliente
     * @param address         Direccion de la vivienda del cliente
     */

    public Person(String name, RUT RUT, EMAIL email, Phone phoneNumber, Address address) {
        this.name = name;
        this.RUT = RUT;
        Email = email;
        this.phoneNumber = phoneNumber;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public RUT getRUT() {
        return RUT;
    }

    public void setRUT(RUT RUT) {
        this.RUT = RUT;
    }

    public EMAIL getEmail() {
        return Email;
    }

    public void setEmail(EMAIL email) {
        Email = email;
    }

    public Phone getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(Phone phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    /**
     * Devuelve una representqacion de los datos en forma de texto de la informacion del cliente y el trabajador
     * incluye las etiquetas de nombre, RUT, Email y Numero de telefono
     * @return Una cadena de texto extructurada con todos los datos del cliente y el trabajador
     */

    @Override
    public String toString(){
        return "---DATOS DE LA PERSONA---" +
                "\nNombre: " + name +
                "\nRUT: " + RUT +
                "\nEmail: " + Email +
                "\nNumero de telefono: " + phoneNumber +
                "\n" + address +
                "\n";

    }

}
