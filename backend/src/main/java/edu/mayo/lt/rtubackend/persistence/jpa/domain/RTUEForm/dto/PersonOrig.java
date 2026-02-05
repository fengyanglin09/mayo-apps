package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto;


import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.util.Date;

@Getter
@Setter
@Accessors(chain = true)
@NoArgsConstructor
public class PersonOrig {

	private Long id;

	private Long formOrigId;

	private String site;

	private String otherSite;

	private String laboratory;

	private String division;

	private String updt_user;

	private Date updt_time;

	private String type;

	private String otherType;

	private String lanId;

	private String name;

	private String phone;

	private String email;

    public PersonOrig(String type) {
        this.type = type;
    }

}
