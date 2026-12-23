package che.arshin.checkup.preprocessing.strategy;

import che.arshin.checkup.entity.MeasuringInstrument;
import che.arshin.checkup.web.dto.MIRequest;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.regex.Pattern;

@Component
public class TTJThermoStrategy implements PreProcessingStrategy{

    private static final List<Pattern> TTJ_THERMO_PATTERN = List.of(
            Pattern.compile("ТТЖ", Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE)
    );

    @Override
    public boolean supports(MeasuringInstrument mi) {
        if (mi.getModel() == null || mi.getModel().isBlank()) return false;
        return TTJ_THERMO_PATTERN.stream()
                .anyMatch(p -> p.matcher(mi.getModel()).find());
    }

    @Override
    public MIRequest process(MeasuringInstrument mi) {
        MIRequest request = new MIRequest();
        request.setMiType("ТТЖ");
        if (mi.getSerialNumber().length() > 3){
            int start = mi.getSerialNumber().length() - 3;
            String searchNumber = mi.getSerialNumber().substring(start);
            request.setMiSearchNumber(searchNumber);
        }
        return request;
    }
}