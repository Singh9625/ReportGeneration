package in.ashokit.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import in.ashokit.entity.CitizenPlan;

public interface CitizenPlanRepository extends JpaRepository<CitizenPlan, Integer> {
	@Query("select distinct(PlanName) from CitizenPlan")   //distinct is a funtion to fetch the unique plan name
	public List<String> getPlanNames();
	@Query("select distinct(planStatus) from CitizenPlna")
	public List<String> getPlanStatus();
	//the above two custom method is required to get the data from DB for the drop Down in UI
}
