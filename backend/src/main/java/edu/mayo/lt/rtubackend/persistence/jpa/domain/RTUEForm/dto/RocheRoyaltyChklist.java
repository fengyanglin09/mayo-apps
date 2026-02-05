package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto;


import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.util.Date;


@Setter
@Getter
@Accessors(chain = true)
public class RocheRoyaltyChklist {
	
	private Long id, requestId, rocheRoyaltyDefId;
	private String updt_user, textValue;	
	private Date updt_time;


}
