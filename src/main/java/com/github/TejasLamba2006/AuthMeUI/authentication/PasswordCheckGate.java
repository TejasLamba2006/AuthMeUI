package com.github.TejasLamba2006.AuthMeUI.authentication;

import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Allows one password check at a time per player.
 *
 * Password checks run off the server thread because the hash is slow by
 * design (bcrypt at AuthMe's default cost takes tens to hundreds of
 * milliseconds). While a check is running, further submissions from the same
 * player are dropped, so repeated clicks cannot queue up hash computations.
 */
public final class PasswordCheckGate {

    private final Set<UUID> running = ConcurrentHashMap.newKeySet();

    /**
     * @return true if the caller may start a check for this player; false if
     *         one is already running (or the id is null)
     */
    public boolean tryBegin(UUID uniqueId) {
        return uniqueId != null && running.add(uniqueId);
    }

    /** Marks the player's check as finished. Safe to call more than once. */
    public void end(UUID uniqueId) {
        if (uniqueId != null) {
            running.remove(uniqueId);
        }
    }

    public boolean isRunning(UUID uniqueId) {
        return uniqueId != null && running.contains(uniqueId);
    }
}
