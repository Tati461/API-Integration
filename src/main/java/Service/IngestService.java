package Service;

import Entity.ScreenElementEntity;
import Repository.ScreenElementRepository;
import Response.IngestResponse;
import ScreenElementRequest.ScreenElementRequest;
import ScreenElements.ScreenElementDTO;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class IngestService {
    private final ScreenElementRepository repo;

    public IngestService(ScreenElementRepository repo) {
        this.repo = repo;
    }

    @Transactional
    public IngestResponse ingest(ScreenElementRequest req) {
        if (!req.getDivisionCode().matches("[A-Z0-9_]{2,20}")) {
            throw new IllegalArgumentException("Invalid divisionCode");
        }

        int saved = 0;
        for (ScreenElementDTO dto : req.getElements()) {
            ScreenElementEntity e = new ScreenElementEntity();
            e.setDivisionCode(req.getDivisionCode());
            e.setScreenName(req.getScreenName());
            e.setElementId(dto.getElementId());
            e.setType(dto.getType());
            e.setLabel(dto.getLabel());
            e.setValue(dto.getValue());
            repo.save(e);
            saved++;
        }

        return new IngestResponse("OK", saved, java.util.UUID.randomUUID().toString());
    }
}


