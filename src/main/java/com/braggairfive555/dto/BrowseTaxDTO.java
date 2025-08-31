package com.braggairfive555.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseTaxDTO {

	private Integer ownerId;

	private Integer taxId;

	private Integer taxStatus;
	
	private Integer nextOrPrevious;
}

