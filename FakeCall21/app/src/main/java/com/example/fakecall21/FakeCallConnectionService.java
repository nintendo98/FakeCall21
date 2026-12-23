package com.example.fakecall21;

import android.net.Uri;
import android.os.Bundle;
import android.telecom.Connection;
import android.telecom.ConnectionRequest;
import android.telecom.ConnectionService;
import android.telecom.PhoneAccountHandle;
import android.telecom.TelecomManager;

public class FakeCallConnectionService extends ConnectionService {
    private static final String EXTRA_INCOMING_CALL_EXTRAS =
            "android.telecom.extra.INCOMING_CALL_EXTRAS";

    @Override
    public Connection onCreateIncomingConnection(
            PhoneAccountHandle connectionManagerPhoneAccount,
            ConnectionRequest request) {

        Bundle extras = request == null ? null : request.getExtras();
        Bundle callExtras = extras == null ? null :
                extras.getBundle(EXTRA_INCOMING_CALL_EXTRAS);

        String name = callExtras == null ? "Unknown caller" :
                callExtras.getString(
                        NativeCallManager.EXTRA_CALLER_NAME, "Unknown caller");

        String number = callExtras == null ? "" :
                callExtras.getString(
                        NativeCallManager.EXTRA_CALLER_NUMBER, "");

        FakeCallConnection connection = new FakeCallConnection();

        Uri address = request == null ? null : request.getAddress();
        if (address == null && !number.isEmpty()) {
            address = Uri.fromParts("tel", number, null);
        }

        if (address != null) {
            connection.setAddress(address, TelecomManager.PRESENTATION_ALLOWED);
        }

        connection.setCallerDisplayName(
                name, TelecomManager.PRESENTATION_ALLOWED);

        connection.setRinging();
        return connection;
    }
}
