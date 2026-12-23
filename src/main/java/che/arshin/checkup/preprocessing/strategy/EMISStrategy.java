package che.arshin.checkup.preprocessing.strategy;

import che.arshin.checkup.entity.MeasuringInstrument;
import che.arshin.checkup.exception.ModificationNotFoundException;
import che.arshin.checkup.exception.MultipleModificationException;
import che.arshin.checkup.preprocessing.model.SearchCriteria;
import che.arshin.checkup.preprocessing.utils.PreProcessingUtils;
import che.arshin.checkup.web.dto.MIRequest;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

@Component
public class EMISStrategy implements PreProcessingStrategy{

    private static final List<Pattern> EMIS_PATTERN = List.of(
            Pattern.compile("эмис-", Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE)
    );
    private static final Map<String, SearchCriteria> MODIFICATIONS = Map.ofEntries(
            Map.entry("эмис-бар",
                    new SearchCriteria("*эмис*", "*бар*", "*давлени*")),
            Map.entry("эмис-ргс",
                    new SearchCriteria("*эмис*", "*ргс*", "*четчик*"))
    );

    @Override
    public boolean supports(MeasuringInstrument mi) {
        if (mi.getModel() == null || mi.getModel().isBlank()) return false;
        return EMIS_PATTERN.stream()
                .anyMatch(p -> p.matcher(mi.getModel()).find());
    }

    @Override
    public MIRequest process(MeasuringInstrument mi) {
        MIRequest request = new MIRequest();
        SearchCriteria criteria = PreProcessingUtils.resolveByModification(
                mi.getModel(),
                MODIFICATIONS
        );
        request.setModification(criteria.modification());
        request.setMiTitle(criteria.miTitle());
        request.setMiType(criteria.miType());
        return request;
    }
}