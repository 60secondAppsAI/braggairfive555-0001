package com.braggairfive555.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggairfive555.domain.CleaningFee;
import com.braggairfive555.dto.CleaningFeeDTO;
import com.braggairfive555.dto.CleaningFeeSearchDTO;
import com.braggairfive555.dto.CleaningFeePageDTO;
import com.braggairfive555.dto.CleaningFeeConvertCriteriaDTO;
import com.braggairfive555.service.GenericService;
import com.braggairfive555.dto.common.RequestDTO;
import com.braggairfive555.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface CleaningFeeService extends GenericService<CleaningFee, Integer> {

	List<CleaningFee> findAll();

	ResultDTO addCleaningFee(CleaningFeeDTO cleaningFeeDTO, RequestDTO requestDTO);

	ResultDTO updateCleaningFee(CleaningFeeDTO cleaningFeeDTO, RequestDTO requestDTO);

    Page<CleaningFee> getAllCleaningFees(Pageable pageable);

    Page<CleaningFee> getAllCleaningFees(Specification<CleaningFee> spec, Pageable pageable);

	ResponseEntity<CleaningFeePageDTO> getCleaningFees(CleaningFeeSearchDTO cleaningFeeSearchDTO);
	
	List<CleaningFeeDTO> convertCleaningFeesToCleaningFeeDTOs(List<CleaningFee> cleaningFees, CleaningFeeConvertCriteriaDTO convertCriteria);

	CleaningFeeDTO getCleaningFeeDTOById(Integer cleaningFeeId);



	
}
