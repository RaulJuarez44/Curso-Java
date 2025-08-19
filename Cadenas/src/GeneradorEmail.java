public class GeneradorEmail {
    public static void main(String[] args) {
        var nombre = "Ubaldo Acosta Soto";
        var nombreNorm = nombre.replace(' ','.');
        var empresa = "Global Mentoring";
        empresa = empresa.strip().replace(" ","");
        var dominio = "com.mx";
        var dominioNorm = "@"+empresa+"."+dominio;
        System.out.println(dominioNorm);
        var emailPrueba = nombreNorm + dominioNorm;
        System.out.println("email: " + emailPrueba.toLowerCase());
    }
}
