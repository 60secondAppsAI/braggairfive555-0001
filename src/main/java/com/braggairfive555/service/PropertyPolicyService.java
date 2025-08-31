package com.braggairfive555.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggairfive555.domain.PropertyPolicy;
import com.braggairfive555.dto.PropertyPolicyDTO;
import com.braggairfive555.dto.PropertyPolicySearchDTO;
import com.braggairfive555.dto.PropertyPolicyPageDTO;
import com.braggairfive555.dto.PropertyPolicyConvertCriteriaDTO;
import com.braggairfive555.service.GenericService;
import com.braggairfive555.dto.common.RequestDTO;
import com.braggairfive555.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface PropertyPolicyService extends GenericService<PropertyPolicy, Integer> {

	List<PropertyPolicy> findAll();

	ResultDTO addPropertyPolicy(PropertyPolicyDTO propertyPolicyDTO, RequestDTO requestDTO);

	ResultDTO updatePropertyPolicy(PropertyPolicyDTO propertyPolicyDTO, RequestDTO requestDTO);

    Page<PropertyPolicy> getAllPropertyPolicys(Pageable pageable);

    Page<PropertyPolicy> getAllPropertyPolicys(Specification<PropertyPolicy> spec, Pageable pageable);

	ResponseEntity<PropertyPolicyPageDTO> getPropertyPolicys(PropertyPolicySearchDTO propertyPolicySearchDTO);
	
	List<PropertyPolicyDTO> convertPropertyPolicysToPropertyPolicyDTOs(List<PropertyPolicy> propertyPolicys, PropertyPolicyConvertCriteriaDTO convertCriteria);

	PropertyPolicyDTO getPropertyPolicyDTOById(Integer propertyPolicyId);



	
}
