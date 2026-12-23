package che.arshin.checkup.preprocessing.strategy;
import che.arshin.checkup.entity.MeasuringInstrument;
import che.arshin.checkup.web.dto.MIRequest;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.regex.Pattern;

@Component
public class BKGRusStrategy implements PreProcessingStrategy{

    private static final List<Pattern> BK_RUS_PATTERN = List.of(
            Pattern.compile("[BВ][KК][- ]", Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE)
    );

    @Override
    public boolean supports(MeasuringInstrument mi) {
        if (mi.getModel() == null || mi.getModel().isBlank()) return false;
        return BK_RUS_PATTERN.stream()
                .anyMatch(p -> p.matcher(mi.getModel()).find());
    }

    @Override
    public MIRequest process(MeasuringInstrument mi) {
       MIRequest request = new MIRequest();
       request.setMiType("/[BВ][KК][- ]{1,}G.*/");
       request.setMiTitle("*газ*");
       //request.setModification("*G*");
       return request;
    }
}