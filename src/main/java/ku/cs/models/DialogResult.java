package ku.cs.models;

public class DialogResult {
    private String firstText;
    private String secondText;
    private String dropdownValue;

    public DialogResult(String firstText, String secondText, String dropdownValue) {
        this.firstText = firstText;
        this.secondText = secondText;
        this.dropdownValue = dropdownValue;
    }

    public String getFirstText() {
        return firstText;
    }

    public String getSecondText() {
        return secondText;
    }

    public String getDropdownValue() {
        return dropdownValue;
    }
}
