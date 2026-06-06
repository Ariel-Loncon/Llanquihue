package app;

import model.*;



public class Main {
    public static void main(String[] args) {
        Scan ScanInput = new Scan( );

    try{
            Address Address1 = new Address(
                    "Santa Emilia",
                    "Santiago",
                    "Metropolitana",
                    7812);

        EMAIL email1 = new EMAIL("asr@gmail.com");
        Phone phone1 = new Phone("987654321");
        String name = ScanInput.leerCadena("Ingrese el nombre: ");
        RUT rut1 = ScanInput.leerRUT("Ingrese el RUT (ej: 12345678-9) con o sin puntos: ");




            Person Person1 = new Person(
                    name,
                    rut1,
                    email1,
                    phone1,
                    Address1);

        /**
         * Datos del trabajador
         */

        Address Address2 = new Address(
                    "las flores",
                    "Llanquihue",
                    "Los lagos",
                    3949);

            RUT rut2 = new RUT("12345679-K");
            EMAIL email2 = new EMAIL("ivan@gmail.com");
            Phone phone2 = new Phone("922222222");

            Employee Employee1 = new Employee(
                    "Ivan",
                    rut2,
                    email2,
                    phone2,
                    Address2,
                    "Guia en terreno");


            System.out.println(Person1);
            System.out.println(Employee1);

        } catch (IllegalArgumentException e) {
            System.out.println("·Error al crear datos: " + e.getMessage());

        }finally {
        ScanInput.cerrar();
    }
    }
}