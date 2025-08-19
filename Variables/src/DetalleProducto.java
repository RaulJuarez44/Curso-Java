public class DetalleProducto {
    public static void main(String[] args) {
        String nombreProducto = "Figura WWE Shawn Michaels";
        float precio = 1549F;
        int cantidad = 5;
        boolean isDisponiblle;
        if (cantidad >=1) {
            isDisponiblle =  true;
        } else{
            isDisponiblle = false;
        }
        //Imprimir valores
        System.out.println(nombreProducto);
        System.out.println(precio);
        System.out.println(cantidad);
        System.out.println(isDisponiblle);
    }
}
