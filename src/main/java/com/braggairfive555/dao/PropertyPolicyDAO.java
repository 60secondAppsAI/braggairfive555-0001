package com.braggairfive555.dao;

import java.util.List;
import java.util.Date;

import com.braggairfive555.dao.GenericDAO;
import com.braggairfive555.domain.PropertyPolicy;




import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

public interface PropertyPolicyDAO extends GenericDAO<PropertyPolicy, Integer> {
  
	List<PropertyPolicy> findAll();
	


}

