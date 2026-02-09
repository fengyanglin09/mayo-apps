package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.enums;

import jakarta.validation.constraints.NotNull;

public enum YnuEnum {

    Yes('Y'), No('N'), Unknown('U');

    private final Character enumVal;

    YnuEnum(Character enumVal) {
        this.enumVal = enumVal;
    }

    public @NotNull Character getEnumVal() {
        return enumVal;
    }

}
