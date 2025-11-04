package tpfinal.scrims.demo.Scrims.services;

import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import tpfinal.scrims.demo.domain.model.Scrim;
import tpfinal.scrims.demo.domain.model.enums.ScrimStatus;
import tpfinal.scrims.demo.repository.IScrimRepository;
import tpfinal.scrims.demo.service.ScrimService.ScrimService;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@Transactional
public class ScrimServiceTest {

    @Autowired
    ScrimService service;
    @Autowired
    IScrimRepository repo;

    @Test
    void serviceGuardaCambioDeEstado() {
        Scrim scrim = new Scrim();
        scrim.setCupos(1);
        repo.save(scrim);

        service.postular(scrim.getId(), 10, "rol");

        Scrim persisted = repo.findById(scrim.getId()).orElseThrow();
        assertEquals(ScrimStatus.LOBBY_ARMADO, persisted.getStatus());
    }
}
