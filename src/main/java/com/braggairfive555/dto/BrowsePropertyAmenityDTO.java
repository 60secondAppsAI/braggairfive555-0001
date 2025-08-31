package com.braggairfive555.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowsePropertyAmenityDTO {

	private Integer ownerId;

	private Integer propertyAmenityId;

	private Integer propertyAmenityStatus;
	
	private Integer nextOrPrevious;
}

