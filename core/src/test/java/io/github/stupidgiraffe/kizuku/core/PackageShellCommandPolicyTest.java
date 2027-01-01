package io.github.stupidgiraffe.kizuku.core;

import org.junit.Test;
import static org.junit.Assert.*;

public class PackageShellCommandPolicyTest {
    @Test public void supportsMorpheBulkAndIndividualSelection() {
        assertTrue(PackageShellCommandPolicy.allows(new String[]{"set-app-links-user-selection","--user","cur","--package","com.checkitt","true","all"}));
        assertTrue(PackageShellCommandPolicy.allows(new String[]{"set-app-links-user-selection","--user","cur","--package","com.checkitt","false","*.ground.news","ground.news"}));
        assertTrue(PackageShellCommandPolicy.allows(new String[]{"set-app-links-allowed","--user","cur","--package","com.checkitt","true"}));
    }
    @Test public void rejectsUnrelatedCommandsAndInvalidScope() {
        assertFalse(PackageShellCommandPolicy.allows(new String[]{"grant","--user","cur","--package","com.checkitt","true"}));
        assertFalse(PackageShellCommandPolicy.allows(new String[]{"set-app-links-allowed","--user","all","--package","com.checkitt","true"}));
        assertFalse(PackageShellCommandPolicy.allows(new String[]{"set-app-links-allowed","--user","cur","--package","all","true"}));
        assertFalse(PackageShellCommandPolicy.allows(new String[]{"set-app-links-allowed","--user","cur","--package","com.checkitt","true","extra"}));
        assertFalse(PackageShellCommandPolicy.allows(new String[]{"set-app-links-user-selection","--user","cur","--package","com.checkitt","true","--user","all"}));
        assertFalse(PackageShellCommandPolicy.allows(new String[]{"set-app-links-user-selection","--user","cur","--package","com.checkitt","true","all","ground.news"}));
        assertFalse(PackageShellCommandPolicy.allows(new String[]{"set-app-links-user-selection","--user","cur","--package","com.checkitt","true","ground.news","all"}));
        assertFalse(PackageShellCommandPolicy.allows(null));
    }
}
