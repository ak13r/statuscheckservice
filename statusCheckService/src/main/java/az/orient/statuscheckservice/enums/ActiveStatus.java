package az.orient.statuscheckservice.enums;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public enum ActiveStatus {
    ACTIVE(1), DEACTIVE(0);

    private int value;

    public int getValue()
    {return this.value;}

}
