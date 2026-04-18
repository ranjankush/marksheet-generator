package com.example.E_Marksheet.dto;


import jakarta.validation.constraints.Min;

public class UpdateMarksheetItemDTO {

    @Min(0)
    private int internalMarks;

    @Min(0)
    private int externalMarks;

    public int getInternalMarks() {
        return internalMarks;
    }

    public void setInternalMarks(int internalMarks) {
        this.internalMarks = internalMarks;
    }

    public int getExternalMarks() {
        return externalMarks;
    }

    public void setExternalMarks(int externalMarks) {
        this.externalMarks = externalMarks;
    }
}
