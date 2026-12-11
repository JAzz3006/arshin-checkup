package che.arshin.checkup.preprocessing.strategy;
import che.arshin.checkup.entity.MeasuringInstrument;
import che.arshin.checkup.web.dto.MIRequest;
import org.springframework.stereotype.Component;

@Component
public class SGMNStrategy implements PreProcessingStrategy{
    @Override
    public boolean supports(MeasuringInstrument mi) {
        return false;
    }

    @Override
    public MIRequest process(MeasuringInstrument mi) {
        return null;
    }
}
