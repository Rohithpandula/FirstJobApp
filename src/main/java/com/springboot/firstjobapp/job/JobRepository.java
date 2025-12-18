package com.springboot.firstjobapp.job;

import org.springframework.data.jpa.repository.JpaRepository;

public interface JobRepository extends JpaRepository<Job , Long> {

    // JobRepository interface is a spring Data JPA repository, we will not instantiate with new keyword
    //insterd Spring Data Jap will create an impl of this interface.
    //this needs


}
