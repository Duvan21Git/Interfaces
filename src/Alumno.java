public class Alumno implements persona {
    private String apellido;

    @Override
    public void dimeTuNombre(String nombre) {
        System.out.println("mi nombre es:" + nombre);
    }

    @Override
    public void dimeTuEdad(int edad) {
        System.out.println("mi edad es:" + edad);
    }

}