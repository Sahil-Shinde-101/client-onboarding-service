package org.dnyanyog.repo;

import java.util.Optional;

import org.dnyanyog.dto.Legal_info;
import org.dnyanyog.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

@Repository
@Component
public interface ClientRepository extends JpaRepository<Client, Long>
{

	
boolean existsClientByPhone(String phone);

boolean existsClientByEmail(String email);

boolean existsClientByLegalBusinessName(String legal_business_name);

@Query(value = "SELECT COUNT(*) FROM clients WHERE JSON_UNQUOTE(JSON_EXTRACT(legal_info, '$.pan')) = ?1", nativeQuery = true)
Long countByPan(String pan);

@Query(value = "SELECT COUNT(*) FROM clients WHERE JSON_UNQUOTE(JSON_EXTRACT(legal_info, '$.gst')) = ?1", nativeQuery = true)
Long countByGst(String gst);

Optional<Client> findByClientId(String clientId);




}






	

	

	
	



	
