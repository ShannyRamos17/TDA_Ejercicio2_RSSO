import java.util.Deque;
import java.util.LinkedList;

public class App {
    
    public static void main(String[] args) {
        
        Deque<String> pagina = new LinkedList<>();
         System.out.println("--------------------");
        pagina.add("https://www.google.com");
        pagina.add("https://www.youtube.com");
        pagina.add("https://www.facebook.com");
        System.out.println("Pagina actual: " + pagina);
        System.out.println("--------------------");

       
        String paginaRetrocedida = pagina.remove();
        System.out.println("Página retrocedida: " + paginaRetrocedida);
        System.out.println("Pagina actual: " + pagina);
        

        
        System.out.println("--------------------");
        String paginaActual = pagina.peek();
        System.out.println("Estás en: " + paginaActual);
        System.out.println("Pagina actual: " + pagina);
        System.out.println("--------------------");

       
        System.out.println("--------------------");
        System.out.println("Nueva página");
        pagina.add("https://www.watsapp.com");
        System.out.println("Pagina actual: " + pagina);
        System.out.println("--------------------");

        
        System.out.println("Contenido ");
        for (String paginas : pagina) {
            System.out.println(paginas);
             System.out.println("--------------------");
        }
    }
}

