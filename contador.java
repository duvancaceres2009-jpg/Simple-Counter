package contador;

public class contador {
    //atributos 
    private int valor;
    //constructor
    public contador(
        int valor
    ){
        this.valor=valor;
    }
    public void mostarValor(){
        System.out.println("el valor es: ");
        System.out.println(valor);
    }
    public void incrementar(){
        valor++;
    }
    public int obtenerValor(){
        return valor;
    }
}
