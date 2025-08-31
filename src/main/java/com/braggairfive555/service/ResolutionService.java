package com.braggairfive555.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggairfive555.domain.Resolution;
import com.braggairfive555.dto.ResolutionDTO;
import com.braggairfive555.dto.ResolutionSearchDTO;
import com.braggairfive555.dto.ResolutionPageDTO;
import com.braggairfive555.dto.ResolutionConvertCriteriaDTO;
import com.braggairfive555.service.GenericService;
import com.braggairfive555.dto.common.RequestDTO;
import com.braggairfive555.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ResolutionService extends GenericService<Resolution, Integer> {

	List<Resolution> findAll();

	ResultDTO addResolution(ResolutionDTO resolutionDTO, RequestDTO requestDTO);

	ResultDTO updateResolution(ResolutionDTO resolutionDTO, RequestDTO requestDTO);

    Page<Resolution> getAllResolutions(Pageable pageable);

    Page<Resolution> getAllResolutions(Specification<Resolution> spec, Pageable pageable);

	ResponseEntity<ResolutionPageDTO> getResolutions(ResolutionSearchDTO resolutionSearchDTO);
	
	List<ResolutionDTO> convertResolutionsToResolutionDTOs(List<Resolution> resolutions, ResolutionConvertCriteriaDTO convertCriteria);

	ResolutionDTO getResolutionDTOById(Integer resolutionId);



	
}
