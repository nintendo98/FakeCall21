package com.example.fakecall21;

import android.telecom.Connection;
import android.telecom.DisconnectCause;

/** UI-only synthetic call. It has no remote endpoint or audio connection. */
public class FakeCallConnection extends Connection {
    @Override public void onAnswer() { setActive(); }
    @Override public void onReject() { finishCall(); }
    @Override public void onDisconnect() { finishCall(); }

    private void finishCall() {
        setDisconnected(new DisconnectCause(DisconnectCause.LOCAL));
        destroy();
    }
}
