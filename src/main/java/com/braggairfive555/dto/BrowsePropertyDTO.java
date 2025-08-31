package com.braggairfive555.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowsePropertyDTO {

	private Integer ownerId;

	private Integer propertyId;

	private Integer propertyStatus;
	
	private Integer nextOrPrevious;
}

