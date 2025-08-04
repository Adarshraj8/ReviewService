package UberBackend.UberReviewService.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import UberBackend.UberReviewService.models.Driver;
@Repository
public interface DriverRepository extends JpaRepository<Driver, Long>{

	Optional<Driver> findByIdAndLicenseNumber(Long id,String licenseNumber);
	List<Driver> findAllByIdIn(List<Long> driverIds);
//	//in raw sql query ,error thrown at runtime
//	@Query(nativeQuery =true, value = "SELECT * FROM Driver WHERE id=:id AND license_number=:licenseNumber")
//	Optional<Driver> rawFindByIdAndLicenseNumber(Long id,String licenseNumber);
//	
//	//@Query(value = "SELECT * FROM Driver WHERE id=:id AND licenseNumber=:licenseNumber")
//	//Optional<Driver> findByIdAndLicense(Long id,String licenseNumber);
//	//in hibernate query error thrown at compile time
//	@Query("FROM Driver d WHERE d.id = :id AND d.licenseNumber = :licenseNumber")
//	Optional<Driver> hqlFindByIdAndLicense(Long id, String licenseNumber);

}
