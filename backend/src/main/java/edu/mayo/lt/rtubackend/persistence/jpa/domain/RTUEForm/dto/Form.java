package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto;


import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.util.Date;
import java.util.Objects;


@Getter
@Setter
@Accessors(chain = true)
public class Form {
	
	public static final String LIFE_CYCLE = "LiveCycle";
	public static final String WEB = "Web";
	public static final String LIFE_CYCLE_VERSION = "v1";

	private Long id;

	private Date updt_time;

	private String updt_user;

	private Long preliminaryId;

	private Long productUseId;

	private Long statusId;

	private Long dispositionId;

	private Long requestId;

	private Date submittedDt;

	private Date propSubDt;

	private String testName;

	private boolean kitMailed;

	private boolean sopMailed;

	private String analytes;

	private boolean thirdPartyRights;

	private String productUseDesc;

	private boolean kitLinked;

	private boolean kitAttached;

	private boolean haveSop;

	private boolean sopLinked;

	private boolean sopAttached;

	private String trackingNumber;

	private boolean regulatoryAssigned = false;

	private String methodAssay;

	private String diseaseCondition;

	private boolean haveKit;
	
	private String type;
	
	private String attachments;

	private String version;


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Form form = (Form) o;
        return isKitMailed() == form.isKitMailed() && isSopMailed() == form.isSopMailed() && isThirdPartyRights() == form.isThirdPartyRights() && isKitLinked() == form.isKitLinked() && isKitAttached() == form.isKitAttached() && isHaveSop() == form.isHaveSop() && isSopLinked() == form.isSopLinked() && isSopAttached() == form.isSopAttached() && isRegulatoryAssigned() == form.isRegulatoryAssigned() && isHaveKit() == form.isHaveKit() && Objects.equals(getId(), form.getId()) && Objects.equals(getUpdt_time(), form.getUpdt_time()) && Objects.equals(getUpdt_user(), form.getUpdt_user()) && Objects.equals(getPreliminaryId(), form.getPreliminaryId()) && Objects.equals(getProductUseId(), form.getProductUseId()) && Objects.equals(getStatusId(), form.getStatusId()) && Objects.equals(getDispositionId(), form.getDispositionId()) && Objects.equals(getRequestId(), form.getRequestId()) && Objects.equals(getSubmittedDt(), form.getSubmittedDt()) && Objects.equals(getPropSubDt(), form.getPropSubDt()) && Objects.equals(getTestName(), form.getTestName()) && Objects.equals(getAnalytes(), form.getAnalytes()) && Objects.equals(getProductUseDesc(), form.getProductUseDesc()) && Objects.equals(getTrackingNumber(), form.getTrackingNumber()) && Objects.equals(getMethodAssay(), form.getMethodAssay()) && Objects.equals(getDiseaseCondition(), form.getDiseaseCondition()) && Objects.equals(getType(), form.getType()) && Objects.equals(getAttachments(), form.getAttachments()) && Objects.equals(getVersion(), form.getVersion());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), getUpdt_time(), getUpdt_user(), getPreliminaryId(), getProductUseId(), getStatusId(), getDispositionId(), getRequestId(), getSubmittedDt(), getPropSubDt(), getTestName(), isKitMailed(), isSopMailed(), getAnalytes(), isThirdPartyRights(), getProductUseDesc(), isKitLinked(), isKitAttached(), isHaveSop(), isSopLinked(), isSopAttached(), getTrackingNumber(), isRegulatoryAssigned(), getMethodAssay(), getDiseaseCondition(), isHaveKit(), getType(), getAttachments(), getVersion());
    }
}
