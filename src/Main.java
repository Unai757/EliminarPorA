import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;


public class Main {
    public static void main(String[] args) {
        //Creamos el hashset y añadimos las frases
        Set<String> frases=new HashSet<>();
        frases.add("Hola que tal");
        frases.add("Anda pepe que tal");
        frases.add("muy bien y tu");
        frases.add("alegro por ti");
        char vocal='a';
        //Creamos el iterador que eliminara las frases del hashset que empiecen por la vocal a
        Iterator<String> it=frases.iterator();
        while(it.hasNext()){
            String frase=it.next();
            String frase2=frase.toLowerCase();
            if(frase2.charAt(0)==vocal){
                it.remove();
            }

        }
        //Después mostramos las frases
        System.out.println(frases);

        }
    }
