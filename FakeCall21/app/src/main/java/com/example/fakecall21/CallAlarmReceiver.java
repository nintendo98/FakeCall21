package com.example.fakecall21;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

public class CallAlarmReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        String name = intent.getStringExtra("name");
        String number = intent.getStringExtra("number");

        if (name == null) name = "Unknown caller";
        if (number == null) number = "";

        try {
            NativeCallManager.requestIncomingCall(context, name, number);
        } catch (Throwable e) {
            Toast.makeText(context, "Telecom failed: " + e.getMessage(),
                    Toast.LENGTH_LONG).show();
        }

        context.getSharedPreferences("fake_call_settings",
                Context.MODE_PRIVATE).edit().putLong("when", 0).apply();
    }
}
