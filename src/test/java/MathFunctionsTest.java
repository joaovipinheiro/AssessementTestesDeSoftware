import br.com.infnet.MathFunctions;
import net.jqwik.api.*;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import static org.junit.jupiter.api.Assertions.*;

public class MathFunctionsTest {

       //1) multiplyByTwo
    @Property(tries = 300)
    public void resultadoSemprePar_aoMultiplicarPorDois(@ForAll int numero) {
        MathFunctions math = new MathFunctions(null); // sem logger
        int resultado = math.MultiplyByTwo(numero);

        assertEquals(0, resultado % 2,
                () -> "Esperado número par, mas obtido " + resultado + " ao multiplicar " + numero);
    }

    @Example
    public void exemplos_multiplicarPorDois() {
        MathFunctions math = new MathFunctions(null);

        assertEquals(10, math.MultiplyByTwo(5));
        assertEquals(0, math.MultiplyByTwo(0));

        int min = Integer.MIN_VALUE;
        int resultado = math.MultiplyByTwo(min);
        assertEquals(0, resultado % 2);
    }


       //2) generateMultiplicationTable
    @Property
    public void tabelaDeMultiplicacao_deveConterMultiplos(
            @ForAll("numeros") int numero,
            @ForAll("limites") int limite) {

        MathFunctions math = new MathFunctions(null);
        int[] tabela = math.GenerateMultiplicationTable(numero, limite);

        assertEquals(limite, tabela.length, "Tamanho da tabela incorreto");

        for (int i = 0; i < limite; i++) {
            int esperado = numero * (i + 1);
            assertEquals(esperado, tabela[i], "Erro na posição " + i);

            if (numero != 0) {
                assertEquals(0, tabela[i] % numero,
                        "O valor " + tabela[i] + " não é múltiplo de " + numero);
            } else {
                assertEquals(0, tabela[i], "Esperado zero quando número base é 0");
            }
        }
    }

    @Provide
    Arbitrary<Integer> numeros() {
        return Arbitraries.integers()
                .between(-1000, 1000)
                .injectDuplicates(0.1);
    }

    @Provide
    Arbitrary<Integer> limites() {
        return Arbitraries.integers().between(0, 200);
    }

       //3) isPrime
    @Property(tries = 200)
    public void isPrime_retornaTrue_paraNumerosPrimos(@ForAll("primosAte10k") int primo) {
        MathFunctions math = new MathFunctions(null);
        assertTrue(math.IsPrime(primo), () -> primo + " deveria ser primo");

        int limite = (int) Math.sqrt(primo);
        for (int d = 2; d <= limite; d++) {
            int finalD = d;
            assertNotEquals(0, primo % d, () -> "Divisor " + finalD + " encontrado para o primo " + primo);
        }
    }

    @Property(tries = 200)
    public void isPrime_retornaFalse_paraNumerosCompostos(@ForAll("compostosAte10k") int composto) {
        MathFunctions math = new MathFunctions(null);
        assertFalse(math.IsPrime(composto), () -> composto + " deveria ser composto");
    }

    @Provide
    Arbitrary<Integer> primosAte10k() {
        List<Integer> primos = gerarPrimos(2, 10_000);
        return Arbitraries.of(primos);
    }

    @Provide
    Arbitrary<Integer> compostosAte10k() {
        List<Integer> primos = gerarPrimos(2, 10_000);
        Set<Integer> conjuntoDePrimos = new HashSet<>(primos);

        List<Integer> compostos = IntStream.rangeClosed(2, 10_000)
                .filter(n -> !conjuntoDePrimos.contains(n))
                .boxed()
                .collect(Collectors.toList());

        return Arbitraries.of(compostos);
    }

    private static List<Integer> gerarPrimos(int inicio, int fim) {
        boolean[] ehComposto = new boolean[fim + 1];

        for (int i = 2; i * i <= fim; i++) {
            if (!ehComposto[i]) {
                for (int j = i * i; j <= fim; j += i) {
                    ehComposto[j] = true;
                }
            }
        }

        List<Integer> primos = new ArrayList<>();
        for (int i = Math.max(2, inicio); i <= fim; i++) {
            if (!ehComposto[i]) {
                primos.add(i);
            }
        }

        return primos;
    }

       //4) calculateAverage
    @Property(tries = 200)
    public void media_deveEstarEntreMinEMax(@ForAll("arraysNaoVazios") int[] numeros) {
        MathFunctions math = new MathFunctions(null);

        double media = math.CalculateAverage(numeros);
        int minimo = Arrays.stream(numeros).min().getAsInt();
        int maximo = Arrays.stream(numeros).max().getAsInt();

        assertTrue(media + 1e-9 >= minimo,
                "Média menor que o mínimo: " + media + " < " + minimo);

        assertTrue(media - 1e-9 <= maximo,
                "Média maior que o máximo: " + media + " > " + maximo);
    }

    @Provide
    Arbitrary<int[]> arraysNaoVazios() {
        return Arbitraries.integers().between(-1_000_000, 1_000_000)
                .list().ofMinSize(1).ofMaxSize(1000)
                .map(lista -> lista.stream().mapToInt(Integer::intValue).toArray());
    }

    @Example
    public void media_deveLancarExcecao_paraArrayNuloOuVazio() {
        MathFunctions math = new MathFunctions(null);

        assertThrows(IllegalArgumentException.class,
                () -> math.CalculateAverage(null));

        assertThrows(IllegalArgumentException.class,
                () -> math.CalculateAverage(new int[0]));
    }
}
