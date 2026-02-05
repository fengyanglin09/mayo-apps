package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.util.Date;


@Getter
@Setter
@Accessors(chain = true)
public class PlatformsOrig {

	private Long id;
	private String updt_user;
	private Date updt_time;
	private boolean luminex;
	private boolean nucleicAcids;
	private boolean clickIt;
	private boolean enzymatic;
	private boolean bridged;
	private boolean trackerSys;
	private boolean prolongGold;
	private boolean bioprdictive;
	private boolean none;


}
