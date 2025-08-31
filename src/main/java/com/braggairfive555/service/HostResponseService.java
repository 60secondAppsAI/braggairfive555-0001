package com.braggairfive555.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggairfive555.domain.HostResponse;
import com.braggairfive555.dto.HostResponseDTO;
import com.braggairfive555.dto.HostResponseSearchDTO;
import com.braggairfive555.dto.HostResponsePageDTO;
import com.braggairfive555.dto.HostResponseConvertCriteriaDTO;
import com.braggairfive555.service.GenericService;
import com.braggairfive555.dto.common.RequestDTO;
import com.braggairfive555.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface HostResponseService extends GenericService<HostResponse, Integer> {

	List<HostResponse> findAll();

	ResultDTO addHostResponse(HostResponseDTO hostResponseDTO, RequestDTO requestDTO);

	ResultDTO updateHostResponse(HostResponseDTO hostResponseDTO, RequestDTO requestDTO);

    Page<HostResponse> getAllHostResponses(Pageable pageable);

    Page<HostResponse> getAllHostResponses(Specification<HostResponse> spec, Pageable pageable);

	ResponseEntity<HostResponsePageDTO> getHostResponses(HostResponseSearchDTO hostResponseSearchDTO);
	
	List<HostResponseDTO> convertHostResponsesToHostResponseDTOs(List<HostResponse> hostResponses, HostResponseConvertCriteriaDTO convertCriteria);

	HostResponseDTO getHostResponseDTOById(Integer hostResponseId);



	
}
