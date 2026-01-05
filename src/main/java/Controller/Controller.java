package Controller;

import Response.IngestResponse;
import ScreenElementRequest.ScreenElementRequest;
import Service.IngestService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/rtam")
public class Controller {

    @RestController
    @RequestMapping("/api/v1/rtam")
    public class IngestController {

        private final IngestService ingestService;

        public IngestController(IngestService ingestService) {
            this.ingestService = ingestService;
        }

        @PostMapping("/screen-elements")
        public ResponseEntity<IngestResponse> ingest(@Valid @RequestBody ScreenElementRequest req) {
            IngestResponse resp = ingestService.ingest(req);
            return ResponseEntity.ok(resp);
        }
    }
}
