import java.util.List;
import java.util.stream.Collectors;

public class ListaPessoas {

    public static List<String> filtrarMulheres(List<String> pessoas) {
        return pessoas.stream()
                .filter(pessoa -> {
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
    }

    public static void main(String[] args) {
        List<String> pessoas = List.of(
                "Sakura - F",
                "Sasuke - M",
                "Hinata - F",
                "Itachi - M",
                "Kurenai - F"
        );

        List<String> mulheres = filtrarMulheres(pessoas);

        System.out.println("Lista de mulheres:");
        mulheres.forEach(System.out::println);
    }
}