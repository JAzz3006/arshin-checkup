package che.arshin.checkup.preprocessing.strategy;

import che.arshin.checkup.entity.MeasuringInstrument;
import che.arshin.checkup.preprocessing.model.SearchCriteria;
import che.arshin.checkup.preprocessing.utils.PreProcessingUtils;
import che.arshin.checkup.web.dto.MIRequest;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

@Component
public class RGDashStrategy implements PreProcessingStrategy{

    private static final List<Pattern> RG_DASH_PATTERN = List.of(
            Pattern.compile("^РГ-", Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE)
    );

    private static final Map<String, SearchCriteria> MODIFICATIONS = Map.ofEntries(
            Map.entry("РГ-Р",
                    new SearchCriteria("*РГ-Р*", "*РГ-Р*", "*четчи*")),
            Map.entry("РГ-Т",
                    new SearchCriteria("*РГ-Т*", "*РГ-Т*", "*четчи*")),
            Map.entry("РГ-40",
                    new SearchCriteria("*РГ-40*", "*РГ-40*", "*четчи*")),
            Map.entry("РГ-100",
                    new SearchCriteria("*РГ-100*", "*РГ-100*", "*четчи*")),
            Map.entry("РГ-250",
                    new SearchCriteria("*РГ-250*", "*РГ-250*", "*четчи*")),
            Map.entry("РГ-400",
                    new SearchCriteria("*РГ-400*", "*РГ-400*", "*четчи*")),
            Map.entry("РГ-600",
                    new SearchCriteria("*РГ-600*", "*РГ-600*", "*четчи*")),
            Map.entry("РГ-1000",
                    new SearchCriteria("*РГ-1000*", "*РГ-1000*", "*четчи*"))
    );

    @Override
    public boolean supports(MeasuringInstrument mi) {
        if (mi.getModel() == null || mi.getModel().isBlank()) return false;
        return RG_DASH_PATTERN.stream()
                .anyMatch(p -> p.matcher(mi.getModel()).find());
    }

    @Override
    public MIRequest process(MeasuringInstrument mi) {
        String model = PreProcessingUtils.extractBeforeSpace(mi.getModel());
        SearchCriteria criteria = PreProcessingUtils.resolveByExactModification(
                model,
                MODIFICATIONS
        );
        MIRequest request = new MIRequest();
        request.setModification(criteria.modification());
        request.setMiTitle(criteria.miTitle());
        request.setMiType(criteria.miType());

        return request;
    }
}