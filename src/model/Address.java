package model;

/**
 * Clase encargada de gestionar los datos de la direccion del cliente y trabajador
 * muestras los datos de direccion en un formato de texto compartido entre cliente y trabajador
 */

public class Address {
    private String street;
    private String city;
    private String region;
    private int number;


    /**
     *
     * @param street  Calle donde se encuentra la vivienda o donde pernocta
     * @param city    Ciudad donde se encuentra la vivienda o donde pernocta
     * @param region  Region (Divicion terrritorial administrativa de chile) donde se encuentra la vivienda o donde pernocta
     * @param number  numero de la vivienda o donde pernocta
     */

    public Address(String street, String city, String region, int number) {
        this.street = street;
        this.city = city;
        this.region = region;
        this.number = number;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    /**
     * Devuelve una representqacion de los datos en forma de texto de la direccion
     * incluye las etiquetas de calle, ciudad, region y numero
     * @return Una cadena de texto extructurada con todos los datos de la direccion
     */

    @Override
    public String toString(){
        return " ---DIRECCION---"+
                "\nCalle: " + street +
                "\nCiudad: " + city +
                "\nRegión: " + region +
                "\nNumero: " + number +
                "\n";
    }

}
