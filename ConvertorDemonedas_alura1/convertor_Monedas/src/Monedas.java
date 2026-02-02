import java.util.Map;

public record Monedas(String base_code,
                      Map<String, Double> conversion_rates) {

    // Si borraste esto, el Menu no funcionará. ¡Agrégalo!
    public double getTasa(String codigo) {
        return conversion_rates.get(codigo);
    }
}
