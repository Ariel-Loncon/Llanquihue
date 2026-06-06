package model;

/**
 * Clase encargada de gestionar los datos del trabajador
 * hereda (resive) datos de la clase Person
 */

public class Employee extends Person {
    private String position;

    /**
     *
     * @param name nombre del trabajador
     * @param RUT RUT(Rol unico tributario) numero de identificacion usado en Chile por el tranbajador
     * @param email direccion de correo electronico del trabajador del recinto
     * @param phoneNumber numero de telefono del trabajador del recinto
     * @param address Direccion de la vivienda del trabajador del recinto
     *
     * @param position Corgo del trabajdor en la agencia de turismo
     */

    public Employee(String name, RUT RUT, EMAIL email, Phone phoneNumber, Address address, String position) {
        super(name, RUT, email, phoneNumber, address);
        this.position = position;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    /**
     *Devuelve una representqacion de los datos en forma de texto de los datos del trabajador
     *incluye la etiqueta cargo, la cual sumara a los de persona
     * @return Una cadena de texto extructurada con todos los datos del trabajador
     */

    @Override
    public String toString() {
        return super.toString() +
                "---EMPLEADO---" +
                "\nCargo: " + position +
                "\n";


    }
}
