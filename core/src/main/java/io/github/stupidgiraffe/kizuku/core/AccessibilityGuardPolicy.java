package io.github.stupidgiraffe.kizuku.core;

/** Pure policy; calling code owns evidence, timing and serialized writes. */
public final class AccessibilityGuardPolicy {
    private AccessibilityGuardPolicy() {}
    public enum Decision { WAIT, REVIEW, HEALTHY, CHECK_BINDING, UNCONFIRMED, RECHECK, RESTORE }

    public static Decision decide(boolean active, boolean eligible, boolean continuous,
            boolean configured, boolean reported, boolean auto, boolean isolated,
            boolean repeated, long ageMillis) {
        if (!active) return Decision.WAIT;
        if (!eligible) return Decision.REVIEW;
        if (configured) {
            if (reported) return Decision.HEALTHY;
            return ageMillis < 10_000 ? Decision.CHECK_BINDING : Decision.UNCONFIRMED;
        }
        if (!continuous || !auto || !isolated || repeated) return Decision.REVIEW;
        return ageMillis < 2_000 ? Decision.RECHECK : Decision.RESTORE;
    }
}
