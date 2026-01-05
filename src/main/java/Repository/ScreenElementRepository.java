package Repository;

import Entity.ScreenElementEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
    @Repository
    public interface  ScreenElementRepository extends JpaRepository<ScreenElementEntity,Long>{
}
