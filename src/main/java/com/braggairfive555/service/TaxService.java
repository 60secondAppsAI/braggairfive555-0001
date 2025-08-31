package com.braggairfive555.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggairfive555.domain.Tax;
import com.braggairfive555.dto.TaxDTO;
import com.braggairfive555.dto.TaxSearchDTO;
import com.braggairfive555.dto.TaxPageDTO;
import com.braggairfive555.dto.TaxConvertCriteriaDTO;
import com.braggairfive555.service.GenericService;
import com.braggairfive555.dto.common.RequestDTO;
import com.braggairfive555.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface TaxService extends GenericService<Tax, Integer> {

	List<Tax> findAll();

	ResultDTO addTax(TaxDTO taxDTO, RequestDTO requestDTO);

	ResultDTO updateTax(TaxDTO taxDTO, RequestDTO requestDTO);

    Page<Tax> getAllTaxs(Pageable pageable);

    Page<Tax> getAllTaxs(Specification<Tax> spec, Pageable pageable);

	ResponseEntity<TaxPageDTO> getTaxs(TaxSearchDTO taxSearchDTO);
	
	List<TaxDTO> convertTaxsToTaxDTOs(List<Tax> taxs, TaxConvertCriteriaDTO convertCriteria);

	TaxDTO getTaxDTOById(Integer taxId);



	
}
