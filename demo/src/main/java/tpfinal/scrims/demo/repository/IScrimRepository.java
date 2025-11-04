package tpfinal.scrims.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tpfinal.scrims.demo.domain.model.Scrim;

@Repository
public interface IScrimRepository extends JpaRepository<Scrim, Integer> {

}
