package com.braggairfive555.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.ZoneId;


import com.braggairfive555.util.Util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.sql.Timestamp;
import java.util.Date;

import com.braggairfive555.domain.PropertyPolicy;
import com.braggairfive555.dto.PropertyPolicyDTO;
import com.braggairfive555.dto.PropertyPolicySearchDTO;
import com.braggairfive555.dto.PropertyPolicyPageDTO;
import com.braggairfive555.service.PropertyPolicyService;
import com.braggairfive555.dto.common.RequestDTO;
import com.braggairfive555.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/propertyPolicy")
@RestController
public class PropertyPolicyController {

	private final static Logger logger = LoggerFactory.getLogger(PropertyPolicyController.class);

	@Autowired
	PropertyPolicyService propertyPolicyService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<PropertyPolicy> getAll() {

		List<PropertyPolicy> propertyPolicys = propertyPolicyService.findAll();
		
		return propertyPolicys;	
	}

	@GetMapping(value = "/{propertyPolicyId}")
	@ResponseBody
	public PropertyPolicyDTO getPropertyPolicy(@PathVariable Integer propertyPolicyId) {
		
		return (propertyPolicyService.getPropertyPolicyDTOById(propertyPolicyId));
	}

 	@RequestMapping(value = "/addPropertyPolicy", method = RequestMethod.POST)
	public ResponseEntity<?> addPropertyPolicy(@RequestBody PropertyPolicyDTO propertyPolicyDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = propertyPolicyService.addPropertyPolicy(propertyPolicyDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/propertyPolicys")
	public ResponseEntity<PropertyPolicyPageDTO> getPropertyPolicys(PropertyPolicySearchDTO propertyPolicySearchDTO) {
 
		return propertyPolicyService.getPropertyPolicys(propertyPolicySearchDTO);
	}	

	@RequestMapping(value = "/updatePropertyPolicy", method = RequestMethod.POST)
	public ResponseEntity<?> updatePropertyPolicy(@RequestBody PropertyPolicyDTO propertyPolicyDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = propertyPolicyService.updatePropertyPolicy(propertyPolicyDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
