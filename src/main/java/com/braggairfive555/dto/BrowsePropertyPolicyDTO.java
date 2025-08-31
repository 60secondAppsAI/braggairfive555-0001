package com.braggairfive555.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowsePropertyPolicyDTO {

	private Integer ownerId;

	private Integer propertyPolicyId;

	private Integer propertyPolicyStatus;
	
	private Integer nextOrPrevious;
}

