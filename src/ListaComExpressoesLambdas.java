import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ListaComExpressoesLambdas {
    public static void main(String[] args) {
        List<String> pessoas = new ArrayList<>();
        pessoas.add("Sakura - F");
        pessoas.add("Sasuke - M");
        pessoas.add("Hinata - F");
        pessoas.add("Itachi - M");
        pessoas.add("Kurenai - F");

        List<String> mulheres = pessoas.stream().filter(pessoa -> {
            String[] partes = pessoa.split("-");
            String nome = partes[0].trim();
            String sexo = partes[1].trim();
            if (sexo.equalsIgnoreCase("F")) {
                return true;
            } else {
                return false;
            }
        })
                .collect(Collectors.toList());
        System.out.println("Lista Feminina:");
        mulheres.forEach(System.out::println);

    }
}
