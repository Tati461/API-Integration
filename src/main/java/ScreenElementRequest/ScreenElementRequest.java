package ScreenElementRequest;

import ScreenElements.ScreenElementDTO;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public class ScreenElementRequest {
    @NotBlank
    private String divisionCode;

    @NotBlank
    private String screenName;

    @NotNull
    private List<ScreenElementDTO> elements;

    public String getDivisionCode() {
        return divisionCode;
    }

    public void setDivisionCode(String divisionCode) {
        this.divisionCode = divisionCode;
    }

    public String getScreenName() {
        return screenName;
    }

    public void setScreenName(String screenName) {
        this.screenName = screenName;
    }

    public List<ScreenElementDTO> getElements() {
        return elements;
    }

    public void setElements(List<ScreenElementDTO> elements) {
        this.elements = elements;
    }
}
