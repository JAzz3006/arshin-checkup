package che.arshin.checkup.preprocessing.strategy;
import che.arshin.checkup.entity.MeasuringInstrument;
import che.arshin.checkup.web.dto.MIRequest;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.regex.Pattern;

@Component
public class TekonStrategy implements PreProcessingStrategy{

    private static final List<Pattern> TEKON_PATTERN = List.of(
            Pattern.compile("тэкон", Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE)
    );

    @Override
    public boolean supports(MeasuringInstrument mi) {
        if (mi.getModel() == null || mi.getModel().isBlank()) return false;
        return TEKON_PATTERN.stream()
                .anyMatch(p -> p.matcher(mi.getModel()).find());
    }

    @Override
    public MIRequest process(MeasuringInstrument mi) {
        MIRequest request = new MIRequest();
        request.setMiType("тэкон*");
        if (mi.getSerialNumber().matches("^0{1,3}[1-9]?/[0-9]+")){
            int start = mi.getSerialNumber().indexOf('/') + 1;
            String serialNumber = mi.getSerialNumber().substring(start);
            request.setMiSearchNumber("*" + serialNumber);
        }else {
            request.setMiSearchNumber("*" + mi.getSerialNumber());
        }
        return request;
    }
}