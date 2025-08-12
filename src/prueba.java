public class prueba {
    public static void main(String[] args) throws Exception {
        Alumno alumno1 = new Alumno();
        alumno1.dimeTuNombre("duvan hurtado");
        alumno1.dimeTuEdad(28);

        Alumno alumno2 = new Alumno();
        alumno2.dimeTuNombre("juan perez");
        alumno2.dimeTuEdad(30);

        Personas persona1 = new Personas("Ana", 25);
        System.out.println(persona1.nombreCompleto());
        Personas persona2 = new Personas("Carlos", 35);
        System.out.println(persona2.nombreCompleto());
        persona1.setNombre("Maria");
        persona1.setEdad(26);
        System.out.println(persona1.nombreCompleto());
        persona1.setNombre("Luis");
        System.out.println(persona1.nombreCompleto());

    }
}
