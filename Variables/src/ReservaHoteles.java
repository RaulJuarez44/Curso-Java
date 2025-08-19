public class ReservaHoteles {
    public static void main(String[] args) {
        var nombreCliente = "Raul Juarez";
        var diasEstancia = 8;
        final var TARIFA = 50;
        var vistaMar = true;
        System.out.println("cliente: "+ nombreCliente);
        System.out.println("Dias de estancia: "+ diasEstancia);
        System.out.println("Tarifa: "+ TARIFA);
        System.out.println("Cuenta con vista al mar: "+ vistaMar);
        nombreCliente = "Pepe Falcon";
        diasEstancia = 3;
        vistaMar = false;
        System.out.println("cliente: "+ nombreCliente);
        System.out.println("dias de estancia: "+ diasEstancia);
        System.out.println("Tarifa: "+ TARIFA);
        System.out.println("Cuenta con vista al mar: "+ vistaMar);
    }
}
