// Ported from SadykovIV/headswap_desk (GPL-3.0), author Ildar Sadykov.
package com.hp8crn9vmd.stream.dex;

import org.junit.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.junit.Assert.*;

/** These early-return cases do not contact Android or start a process. */
public final class ManualAccessLauncherEntryTest {
    @Test public void activationCommandsUseTheInstalledIdAndActualImplementationClasses() {
        String installed = com.hp8crn9vmd.stream.BuildConfig.APPLICATION_ID;
        assertEquals(installed + "/" + DelegatedDesktopInstrumentation.class.getName(), ManualAccessPolicy.component(installed));
        assertEquals(ManualAccessLauncher.class.getName(), ManualAccessPolicy.ENTRY);
    }
    @Test public void notificationListenerComponentUsesTheInstalledIdAndTheActualClass() {
        String installed = com.hp8crn9vmd.stream.BuildConfig.APPLICATION_ID;
        String listener = com.hp8crn9vmd.stream.notify.StreamNotificationListener.class.getName();
        assertEquals(installed + "/" + listener, ManualAccessPolicy.notificationListener(installed));
        // the smoke build (applicationId suffix) must still point at the namespace class
        assertEquals("com.hp8crn9vmd.stream.smoke/" + listener,
            ManualAccessPolicy.notificationListener("com.hp8crn9vmd.stream.smoke"));
    }
    @Test public void helpReturnsZeroWithoutExitingTheCaller() throws Exception {
        PrintStream previous = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try {
            System.setOut(new PrintStream(output, true, "UTF-8"));
            assertEquals(0, ManualAccessLauncher.run(new String[]{"--help"}));
        } finally { System.setOut(previous); }
        assertTrue(output.toString("UTF-8").contains("Stream ADB activation"));
        assertFalse(output.toString("UTF-8").contains("STREAM_READY"));
    }
    @Test public void invalidArgumentsReturnFailureWithoutActivation() throws Exception {
        PrintStream previous = System.err;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try {
            System.setErr(new PrintStream(output, true, "UTF-8"));
            assertEquals(1, ManualAccessLauncher.run(new String[]{"--unknown"}));
        } finally { System.setErr(previous); }
        assertTrue(output.toString("UTF-8").contains("Активация не завершена"));
        assertFalse(output.toString("UTF-8").contains("STREAM_READY"));
    }
    @Test public void missingTokenReturnsFailureWithoutTouchingAndroid() throws Exception {
        PrintStream previous = System.err;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try {
            System.setErr(new PrintStream(output, true, "UTF-8"));
            assertEquals(1, ManualAccessLauncher.run(new String[]{"--package", "com.hp8crn9vmd.stream"}));
            assertEquals(1, ManualAccessLauncher.run(new String[]{}));
        } finally { System.setErr(previous); }
        assertTrue(output.toString("UTF-8").contains("--token"));
        assertFalse(output.toString("UTF-8").contains("STREAM_READY"));
    }
}
