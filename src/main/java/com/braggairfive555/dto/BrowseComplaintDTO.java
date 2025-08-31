package com.braggairfive555.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseComplaintDTO {

	private Integer ownerId;

	private Integer complaintId;

	private Integer complaintStatus;
	
	private Integer nextOrPrevious;
}

