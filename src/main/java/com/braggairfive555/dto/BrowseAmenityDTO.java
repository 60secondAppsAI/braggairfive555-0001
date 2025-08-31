package com.braggairfive555.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseAmenityDTO {

	private Integer ownerId;

	private Integer amenityId;

	private Integer amenityStatus;
	
	private Integer nextOrPrevious;
}

