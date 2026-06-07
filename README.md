[README_plantilla_EFT.md](https://github.com/user-attachments/files/28673507/README_plantilla_EFT.md)

![Duoc UC](https://www.duoc.cl/wp-content/uploads/2022/09/logo-0.png)
# 🧠 Evaluación Final Transversal – Desarrollo Orientado a Objetos I

## 👤 Autor del proyecto
- **Nombre completo:** [Ariel Gustavo Loncon Lefimil]
- **Sección:** [009A]
- **Carrera:** Desarrollo de aplicaciones
- **Sede:** [Online]

---

## 📘 Descripción general del sistema
Este proyecto consiste en el diseño e implementación de un prototipo inicial de sistema orientado a objetos para la agencia de turismo **Llanquihue Tour**, ubicada en la comuna de Llanquihue, Región de Los Lagos. Con más de 10 años de experiencia en la organización de rutas gastronómicas, excursiones culturales y tours personalizados, la agencia requería modernizar sus procesos debido a las dificultades derivadas de la gestión manual de la información.

---

## 🧱 Estructura general del proyecto
## Características Principales (POO)
* **Encapsulamiento:** Todos los atributos de las clases del dominio son privados (`private`) y cuentan con métodos de acceso públicos (`getters` y `setters`).
* **Composición:** Implementación de relaciones lógicas donde una clase contiene a otra como atributo central (por ejemplo, la dirección residencial de una persona).
* **Herencia:** Extensión de clases base generales para representar de manera eficiente y jerárquica los roles específicos dentro del ecosistema de la agencia (como los empleados).
* **Sobrescritura:** Uso del método `toString()` en todas las entidades para asegurar un formato de salida limpio, legible y estandarizado por consola.
```plaintext
📁 src/
├── app/
│   └── Main.java             # Clase principal que ejecuta el sistema y valida las instancias.
└── model/
    ├── Address.java          # Clase base general que unifica los datos de la direccion.
    ├── EMAIL.java            # Clase que valida el correo electronico.
    └── Employee.java         # Clase especializada que herede/extiende de Persona.
    └── Person.java           # Clase base general de los datos del cliente y trabajador.
    └── Phone.java            # Clase que valida el numero de telefono
    └── RUT.java              # Clase que valida el rol unico tributario(RUT).
    └── Scan.java             # Clase especializada en resivir los datos ingreasados del scanner.
---


**Fecha de entrega:** \[08/06/2025]

---

© Duoc UC | Escuela de Informática y Telecomunicaciones | Evaluación Final Transversal EFT




