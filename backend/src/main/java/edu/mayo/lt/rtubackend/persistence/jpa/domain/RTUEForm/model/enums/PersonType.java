package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum PersonType {
    ASSISTANT_SUPERVISOR_1("Assistant Supervisor1"),
    LIAISON_ASSIG("LiaisonAssig"),
    SUPERVISOR("Supervisor"),
    TECHNICAL_SPECIALIST("Technical Specialist"),
    CONSULTANT("Consultant"),
    OTHER_TECHNICAL_SPECIALIST("Other Technical Specialist"),
    DEVELOPMENT_TECH_1("Development Tech1"),
    OTHER("Other"),
    SUBMITTER("Submitter"),
    REGULATORY_USER("RegulatoryUser"),
    OTHER_DEVELOPMENT_TECH("Other Development Tech"),
    ADDITIONAL_OTHER_EQ_OTHER("Additional Other=Other"),
    TECHNICAL_SPECIALIST_1("Technical Specialist1"),
    LIAISON_SUB("LiaisonSub"),
    QUALITY_SPECIALIST("Quality Specialist"),
    CONTRACTOR("contractor"),
    DEVELOPMENT_TECH("Development Tech"),
    DEVTECH("DevTech"),
    DEVELOPER("developer"),
    LICENSE_MGR("LicenseMgr"),
    TEAM_MANAGER("team manager"),
    ADDITIONAL_OTHER("Additional Other"),
    SPECIAL_DEVELOPER("special developer"),
    DEVTECH_2("DevTech2"),
    LICENSE_MGR_SEC("LicenseMgrSec"),
    ASSISTANT_SUPERVISOR("Assistant Supervisor"),
    CONSULTANT_2("Consultant2");

    private final String label;

    PersonType(String label) {
        this.label = label;
    }

    @JsonValue
    public String getLabel() {
        return label;
    }

    @Override
    public String toString() {
        return label;
    }

    @JsonCreator
    public static PersonType fromString(String value) {
        if (value == null) return null;
        for (PersonType pt : values()) {
            if (pt.name().equalsIgnoreCase(value) || pt.label.equalsIgnoreCase(value)) {
                return pt;
            }
        }
        throw new IllegalArgumentException("Unknown PersonType: " + value);
    }

}
