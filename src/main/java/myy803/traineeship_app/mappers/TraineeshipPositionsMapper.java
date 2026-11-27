package myy803.traineeship_app.mappers;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import myy803.traineeship_app.domain.TraineeshipPosition;

@Repository
public interface TraineeshipPositionsMapper extends JpaRepository<TraineeshipPosition, Integer> {
	List<TraineeshipPosition> findByTopicsContaining(String username);
	Optional<TraineeshipPosition> findById(Integer id);
	List<TraineeshipPosition> findByTopicsContainingAndIsAssignedFalse(String username);
	@Query("SELECT tp FROM TraineeshipPosition tp WHERE tp.company.username = :username AND tp.isAssigned = true")
	List<TraineeshipPosition> findAssignedPositionsByUsername(@Param("username") String username);
	@Query("SELECT tp FROM TraineeshipPosition tp WHERE tp.isAvailable = true")
	List<TraineeshipPosition> findByIsAvailableTrue();
}
