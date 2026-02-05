package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.util.Date;


@Getter
@Setter
@Accessors(chain = true)
public class FormOrig {

	private Long id;

	private Long preliminaryOrigId;

	private Long requestOrigId;

	private String updt_user;

	private Date updt_time;

	private String trackingNumber;

	private Date submittedDt;

	private String testName;

	private String productUse;

	private String productUseDesc;

	private String kitURL;

	private boolean kitLinked;

	private boolean kitAttached;

	private boolean kitMailed;

	private boolean haveSOP;

	private String sopURL;

	private boolean sopLinked;

	private boolean sopAttached;

	private boolean sopMailed;

	private String analytes;

	private String methodAssay;

	private String diseaseCondition;

	private boolean haveKit;
	
	private String type;
	
	private String attachments;

	private String version;

	private boolean thirdPartyRights;

	private Date propSubDt;


}
