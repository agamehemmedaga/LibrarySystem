package az.librarysystem.Repository;
import az.librarysystem.Entity.LibraryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface LibraryRepository extends JpaRepository<LibraryEntity, Long>{
}
