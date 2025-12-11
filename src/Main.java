//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Grafo g =new Grafo();
        g.agregarVertices("A");
        g.agregarVertices("B");
        g.agregarVertices("C");
        g.agregarVertices("D");
        g.agregarAristas("A", "B");
        g.agregarAristas("D", "B");
        g.agregarAristas("C", "A");
        g.agregarAristas("A", "D");
        g.imprimir();
    }
}