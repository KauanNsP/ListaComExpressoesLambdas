import static org.junit.Assert.*;
import java.util.List;
import org.junit.Test;

public class ListaPessoasTest {

    @Test
    public void testFiltrarMulheres() {
        List<String> pessoas = List.of(
                "Sakura - F",
                "Sasuke - M",
                "Hinata - F",
                "Itachi - M",
                "Kurenai - F"
        );

        List<String> mulheres = ListaPessoas.filtrarMulheres(pessoas);

        List<String> esperado = List.of(
                "Sakura - F",
                "Hinata - F",
                "Kurenai - F"
        );

        assertEquals(esperado, mulheres);
    }

    @Test
    public void testListaVazia() {
        List<String> pessoas = List.of();
        List<String> mulheres = ListaPessoas.filtrarMulheres(pessoas);
        assertTrue(mulheres.isEmpty());
    }

    @Test
    public void testApenasHomens() {
        List<String> pessoas = List.of(
                "Sasuke - M",
                "Itachi - M"
        );
        List<String> mulheres = ListaPessoas.filtrarMulheres(pessoas);
        assertTrue(mulheres.isEmpty());
    }
}