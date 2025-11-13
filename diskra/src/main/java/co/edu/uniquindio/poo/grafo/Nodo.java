package co.edu.uniquindio.poo.grafo;

public class Nodo <T extends Comparable> {
    private T valor;

    public Nodo(T valor){
        this.valor = valor;
    }

    public T getValor() {
        return valor;
    }

    public void setValor(T valor) {
        this.valor = valor;
    }
}
