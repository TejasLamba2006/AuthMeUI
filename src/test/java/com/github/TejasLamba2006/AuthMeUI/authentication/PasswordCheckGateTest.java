package com.github.TejasLamba2006.AuthMeUI.authentication;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PasswordCheckGateTest {

    @Test
    void secondSubmissionIsRefusedWhileFirstIsRunning() {
        PasswordCheckGate gate = new PasswordCheckGate();
        UUID player = UUID.randomUUID();

        assertTrue(gate.tryBegin(player));
        assertTrue(gate.isRunning(player));
        assertFalse(gate.tryBegin(player));
    }

    @Test
    void playerCanSubmitAgainAfterCheckEnds() {
        PasswordCheckGate gate = new PasswordCheckGate();
        UUID player = UUID.randomUUID();

        assertTrue(gate.tryBegin(player));
        gate.end(player);

        assertFalse(gate.isRunning(player));
        assertTrue(gate.tryBegin(player));
    }

    @Test
    void playersDoNotBlockEachOther() {
        PasswordCheckGate gate = new PasswordCheckGate();

        assertTrue(gate.tryBegin(UUID.randomUUID()));
        assertTrue(gate.tryBegin(UUID.randomUUID()));
    }

    @Test
    void endIsSafeWhenNothingIsRunning() {
        PasswordCheckGate gate = new PasswordCheckGate();
        UUID player = UUID.randomUUID();

        gate.end(player);
        gate.end(player);

        assertTrue(gate.tryBegin(player));
    }

    @Test
    void nullIdIsNeverAccepted() {
        PasswordCheckGate gate = new PasswordCheckGate();

        assertFalse(gate.tryBegin(null));
        assertFalse(gate.isRunning(null));
        gate.end(null);
    }
}
