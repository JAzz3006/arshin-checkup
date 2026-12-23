package che.arshin.checkup.preprocessing.utils;
import che.arshin.checkup.exception.ModificationNotFoundException;
import che.arshin.checkup.exception.MultipleModificationException;
import che.arshin.checkup.preprocessing.model.SearchCriteria;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public final class PreProcessingUtils {

    private PreProcessingUtils(){}

    public static SearchCriteria resolveByModification(
            String model,
            Map<String, SearchCriteria> modifications){

        String normalizedModel = model.toLowerCase(Locale.ROOT);
        List<SearchCriteria> criteria = modifications.entrySet().stream()
                .filter(e -> normalizedModel.contains(e.getKey().toLowerCase(Locale.ROOT)))
                .map(e -> e.getValue())
                .toList();

        if (criteria.size() > 1){
            throw new MultipleModificationException("Не получилось однозначно определить модификацию для " + model);
        }
        return criteria.stream()
                .findFirst()
                .orElseThrow(() -> new ModificationNotFoundException("Не найдена модификация для " + model));
    }

    public static SearchCriteria resolveByExactModification(
            String model,
            Map<String, SearchCriteria> modifications){

        return modifications.entrySet().stream()
                .filter(e -> model.equalsIgnoreCase(e.getKey()))
                .map(e -> e.getValue())
                .findFirst()
                .orElseThrow(() -> new ModificationNotFoundException("Не найдена модификация для " + model));
    }

    public static String extractBeforeSpace(String model){
        int end = model.indexOf(' ');
        return end == -1 ? model : model.substring(0, end);
    }
}