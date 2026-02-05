package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.util.Date;

@Getter
@Setter
@Accessors(chain = true)
public class Person {

	private Long id;

	private Long formId;

	private Long laboratoryId;

	private Long divisionId;
	
	private Long siteId;
	
	private String otherSite;

	private String updt_user;

	private Date updt_time;

	private String type;
	
	private String otherType;

	private String lanId;

	private String name;

	private String phone;

	private String email;
	
	private boolean active;	


}
