package dev.ironmancreate.suit;

/**
 * Independent attachment points for the Iron Man suit.
 *
 * The slot layout is original to this project and is intentionally more
 * specific than a single "arm" slot: left and right forearms can be upgraded
 * independently, while the back slot is reserved for flight hardware.
 */
public enum SuitModuleSlot {
    HELMET("helmet"),
    CHEST("chest"),
    LEFT_FOREARM("left_forearm"),
    RIGHT_FOREARM("right_forearm"),
    BACK("back"),
    LEGS("legs"),
    BOOTS("boots");

    private final String id;

    SuitModuleSlot(String id) {
        this.id = id;
    }

    public String id() {
        return id;
    }

    public String translationKey() {
        return "slot.ironman_create." + id;
    }
}
