public class IndicesCadena {
    public static void main(String[] args) {
        //Manejo de indices en una cadena
        var cadena1 = "Hola Mundo";




        //Recuperar el primer caracter
        var primerCaracter = cadena1.charAt(0);//recupera el caracter de 'H'
        System.out.println("primerCarcter = "+ primerCaracter);
        //Recuperar el ultimo caracter (en la posiicion 9)
        var ultimoCaracter = cadena1.charAt(9);
        System.out.println("ultimoCaracter = "+ ultimoCaracter);
        //Recuperar el caracter 'm'
        var medioCaracter = cadena1.charAt(5);
        System.out.println("Caracter 5 = "+ medioCaracter);

    }
}
