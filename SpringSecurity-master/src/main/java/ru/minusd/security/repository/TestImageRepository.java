package ru.minusd.security.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.minusd.security.domain.entity.TestImage;


@Repository
public interface TestImageRepository extends JpaRepository<TestImage, Long> {

}
