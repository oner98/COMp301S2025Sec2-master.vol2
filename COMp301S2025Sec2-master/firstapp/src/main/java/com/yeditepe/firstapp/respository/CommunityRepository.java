package com.yeditepe.firstapp.respository;

import com.yeditepe.firstapp.entity.Community;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

public interface CommunityRepository
extends JpaRepository  <Community , Long>  {
    @Repository
}
