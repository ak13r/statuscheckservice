package az.orient.statuscheckservice.enums;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public enum EnumStatus {
    PENDING(4),
    EMAIL_SENDED(3),
    REGISTRATION_PENDING(2),
    SUCCESS(1);

    private int value;

    public int getValue() {
        return this.value;
    }


}
