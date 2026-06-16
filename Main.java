package contador;

public class Main {
    public static void main(String[] args) {
        //crear contador 
        contador miContador = new contador(15);
        //aumentar 
        miContador.incrementar();
        miContador.incrementar();
        miContador.incrementar();
        miContador.incrementar();
        //mostrar 
        int  valorActual = miContador.obtenerValor();
        System.out.println("el valor resultante es: "+ valorActual);
    }
}
