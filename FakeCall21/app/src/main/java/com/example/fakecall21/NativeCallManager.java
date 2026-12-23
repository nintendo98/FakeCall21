package com.example.fakecall21;

import android.content.ComponentName;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.telecom.PhoneAccount;
import android.telecom.PhoneAccountHandle;
import android.telecom.TelecomManager;

/** Requests a synthetic incoming call through Android Telecom. */
public final class NativeCallManager {
    private static final String ACCOUNT_ID = "fakecall21";
    static final String EXTRA_CALLER_NAME = "com.example.fakecall21.extra.CALLER_NAME";
    static final String EXTRA_CALLER_NUMBER = "com.example.fakecall21.extra.CALLER_NUMBER";
    private static final String EXTRA_INCOMING_CALL_ADDRESS = "android.telecom.extra.INCOMING_CALL_ADDRESS";
    private static final String EXTRA_INCOMING_CALL_EXTRAS = "android.telecom.extra.INCOMING_CALL_EXTRAS";

    private NativeCallManager() { }

    private static PhoneAccountHandle getHandle(Context context) {
        return new PhoneAccountHandle(
                new ComponentName(context, FakeCallConnectionService.class), ACCOUNT_ID);
    }

    public static void registerPhoneAccount(Context context) {
        TelecomManager telecom = (TelecomManager) context.getSystemService(Context.TELECOM_SERVICE);
        if (telecom == null) throw new IllegalStateException("Android Telecom service is unavailable");

        PhoneAccount account = new PhoneAccount.Builder(getHandle(context), "Fake Call 21")
                .setCapabilities(PhoneAccount.CAPABILITY_CALL_PROVIDER)
                .addSupportedUriScheme("tel")
                .build();
        telecom.registerPhoneAccount(account);
    }

    public static void requestIncomingCall(Context context, String callerName, String callerNumber) {
        registerPhoneAccount(context);
        TelecomManager telecom = (TelecomManager) context.getSystemService(Context.TELECOM_SERVICE);
        if (telecom == null) throw new IllegalStateException("Android Telecom service is unavailable");

        String number = callerNumber == null ? "" : callerNumber;
        Bundle extras = new Bundle();
        extras.putParcelable(EXTRA_INCOMING_CALL_ADDRESS, Uri.fromParts("tel", number, null));
        Bundle callExtras = new Bundle();
        callExtras.putString(EXTRA_CALLER_NAME, callerName == null ? "Unknown caller" : callerName);
        callExtras.putString(EXTRA_CALLER_NUMBER, number);
        extras.putBundle(EXTRA_INCOMING_CALL_EXTRAS, callExtras);
        telecom.addNewIncomingCall(getHandle(context), extras);
    }
}
