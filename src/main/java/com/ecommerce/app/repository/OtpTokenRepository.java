package com.ecommerce.app.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.ecommerce.app.entity.OtpTokenEntity;

public interface OtpTokenRepository extends JpaRepository<OtpTokenEntity, Integer>{

	Optional<OtpTokenEntity> findByEmail(String email);

	Optional<OtpTokenEntity> findByMobileNumber(String mobileNumber);

}
