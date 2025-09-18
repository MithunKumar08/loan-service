package com.mithun.eureka.loan.repo;

import com.mithun.eureka.loan.entity.PersonalEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringBatchRepo extends JpaRepository<PersonalEntity,Long> {
}
