package com.braggairfive555.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseResolutionDTO {

	private Integer ownerId;

	private Integer resolutionId;

	private Integer resolutionStatus;
	
	private Integer nextOrPrevious;
}

