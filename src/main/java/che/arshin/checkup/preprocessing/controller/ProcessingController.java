package che.arshin.checkup.preprocessing.controller;
import che.arshin.checkup.preprocessing.service.PreProcessStatus;
import che.arshin.checkup.preprocessing.service.ProcessingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/mi/preprocess")
public class ProcessingController {

    private final ProcessingService processingService;

    @PostMapping("/all")
    public ResponseEntity<Map<PreProcessStatus, Long>> preprocessAllMI(){
        return ResponseEntity.ok(
                processingService.preProcessManager(
                        processingService.preProcessAll()
                )
        );
    }

    @PostMapping("/by-pattern")
    public ResponseEntity<Map<PreProcessStatus, Long>> preprocessByPattern(@RequestParam String pattern){
        return ResponseEntity.ok(
                processingService.preProcessManager(
                        processingService.preProcessByPattern(pattern)
                )
        );
    }
}