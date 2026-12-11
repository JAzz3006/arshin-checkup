package che.arshin.checkup.preprocessing.strategy;
import che.arshin.checkup.entity.MeasuringInstrument;
import che.arshin.checkup.exception.ModificationNotFoundException;
import che.arshin.checkup.exception.MultipleModificationException;
import che.arshin.checkup.preprocessing.model.SearchCriteria;
import che.arshin.checkup.web.dto.MIRequest;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

@Component
public class TSPDashNumberStrategy implements PreProcessingStrategy{

    private static final List<Pattern> TSP_DASH_NUMBER_PATTERN = List.of(
            Pattern.compile("^ТСП-[0-9.-]{2,}", Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE)
    );

    private static final Map<String, SearchCriteria> MODIFICATIONS = Map.ofEntries(
            Map.entry("ТСП-0193",
                    new SearchCriteria(null, "ТСП-0193*", "*термо*")),
            Map.entry("ТСП-1187",
                    new SearchCriteria(null, "ТСП-1187*", "*термо*")),
            Map.entry("ТСП-002",
                    new SearchCriteria(null, "ТСП-002*", "*термо*")),
            Map.entry("ТСП-1199",
                    new SearchCriteria(null, "ТСП-1199*", "*термо*")),
            Map.entry("ТСП-0196",
                    new SearchCriteria(null, "ТСП-0196*", "*термо*")),
            Map.entry("ТСП-11.",
                    new SearchCriteria(null, "ТСП-Н*", "*термо*"))
    );

    @Override
    public boolean supports(MeasuringInstrument mi) {
        if (mi.getModel() == null || mi.getModel().isBlank()) return false;
        return TSP_DASH_NUMBER_PATTERN.stream()
                .anyMatch(p -> p.matcher(mi.getModel()).find());
    }

    @Override
    public MIRequest process(MeasuringInstrument mi) {
        MIRequest request = new MIRequest();
        List<SearchCriteria> criteriaList = MODIFICATIONS.entrySet().stream()
                .filter(e -> mi.getModel().toLowerCase(Locale.ROOT).startsWith(e.getKey().toLowerCase(Locale.ROOT)))
                .map(e -> e.getValue())
                .toList();
        if (criteriaList.size() > 1){
            throw new MultipleModificationException("Не получилось однозначно определить модификацию для " + mi.getModel());
        }
        SearchCriteria criteria = criteriaList.stream()
                .findFirst()
                .orElseThrow(() -> new ModificationNotFoundException("Не найдена модификация для " + mi.getModel()));
        request.setModification(criteria.modification());
        request.setMiTitle(criteria.miTitle());
        request.setMiType(criteria.miType());

        return request;
    }
}