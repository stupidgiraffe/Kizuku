package io.github.stupidgiraffe.kizuku.core;

import org.junit.Test;
import static org.junit.Assert.*;

public class AccessibilityGuardPolicyTest {
    private AccessibilityGuardPolicy.Decision decide(boolean active, boolean eligible, boolean continuous,
            boolean configured, boolean reported, boolean auto, boolean isolated, boolean repeated, long age) {
        return AccessibilityGuardPolicy.decide(active, eligible, continuous, configured, reported,
                auto, isolated, repeated, age);
    }

    @Test public void stopsDominate() {
        assertEquals(AccessibilityGuardPolicy.Decision.WAIT, decide(false,true,true,false,false,true,true,false,3000));
        assertEquals(AccessibilityGuardPolicy.Decision.REVIEW, decide(true,false,true,false,false,true,true,false,3000));
    }
    @Test public void neverCyclesEnabledServices() {
        assertEquals(AccessibilityGuardPolicy.Decision.HEALTHY, decide(true,true,true,true,true,true,true,false,0));
        assertEquals(AccessibilityGuardPolicy.Decision.CHECK_BINDING, decide(true,true,true,true,false,true,true,false,9999));
        assertEquals(AccessibilityGuardPolicy.Decision.UNCONFIRMED, decide(true,true,true,true,false,true,true,false,10000));
    }
    @Test public void requiresContinuousIsolatedLoss() {
        assertEquals(AccessibilityGuardPolicy.Decision.REVIEW, decide(true,true,false,false,false,true,true,false,3000));
        assertEquals(AccessibilityGuardPolicy.Decision.REVIEW, decide(true,true,true,false,false,true,false,false,3000));
        assertEquals(AccessibilityGuardPolicy.Decision.REVIEW, decide(true,true,true,false,false,false,true,false,3000));
        assertEquals(AccessibilityGuardPolicy.Decision.REVIEW, decide(true,true,true,false,false,true,true,true,3000));
    }
    @Test public void confirmsBeforeSingleRepair() {
        assertEquals(AccessibilityGuardPolicy.Decision.RECHECK, decide(true,true,true,false,false,true,true,false,1999));
        assertEquals(AccessibilityGuardPolicy.Decision.RESTORE, decide(true,true,true,false,false,true,true,false,2000));
    }
}
