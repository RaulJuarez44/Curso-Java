public class TipoVar {
    public static void main(String[] args) {
        System.out.println("***Uso de var en Java***");
        //Sin el uso de var
        String nombre1 = "Juan";
        System.out.println("nombre 1" +nombre1);
        //Con el uso de var
        var nombre2 = "Carlos";
        System.out.println("nombre2: "+nombre2);
        //Otras variables
        var edad = 30;
        System.out.println("edad = "+ edad);
        var sueldo = 5000.5F; //Se infiere tipo float
        var esCasado = false; //Se infiere tipo boolean
        esCasado = true;

    }
}
