package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto;


import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.util.Date;

@Getter
@Setter
@Accessors(chain = true)
public class RocheRoyaltyChklistOrig {
	
	private Long id, requestOrigId, rocheRoyaltyDefId;
	private String updt_user, eformField, value;
	private Date updt_time;

}
