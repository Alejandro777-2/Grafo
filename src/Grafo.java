import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Grafo {
    private Map<String, List<String>> vertices;
    public  Grafo (){
        vertices = new HashMap<>();
    }
    public void agregarVertices(String vertice ){
        vertices.putIfAbsent(vertice,new ArrayList<>());
    }
    public void agregarAristas(String a1, String a2){
        vertices.get(a1).add(a2);
        //vertices.get(a2).add(a1);
    }
    public List<String> obtenerAdiacente( String vertice){
        return vertices.get(vertice);

    }
    public void imprimir(){
        for(String v :vertices.keySet()){
            System.out.print(v+ "-> ");
            for(String adVertice : vertices.get(v)){
                System.out.print(adVertice + " ");
            }
            System.out.println();
        }
    }

}
