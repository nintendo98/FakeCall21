
package com.example.fakecall21;

import android.app.*;
import android.content.*;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.*;

public class MainActivity extends Activity {
    EditText name, number, delay;
    int dp(int n) {
        return (int)(n * getResources().getDisplayMetrics().density + .5f);
    }

    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().setStatusBarColor(Color.rgb(16,42,67));

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(1);
        root.setPadding(dp(22),dp(24),dp(22),dp(20));
        root.setBackgroundColor(Color.rgb(244,247,250));

        TextView title = new TextView(this);
        title.setText("Fake Call 21");
        title.setTextSize(28);
        root.addView(title);

        name = field("Caller name");
        number = field("Phone number");
        delay = field("Delay in seconds");
        delay.setInputType(2);
        delay.setText("10");

        root.addView(name);
        root.addView(number);
        root.addView(delay);

        Button now = new Button(this);
        now.setText("REQUEST NATIVE INCOMING CALL");
        root.addView(now);
        now.setOnClickListener(v -> requestCall());

        Button schedule = new Button(this);
        schedule.setText("SCHEDULE NATIVE CALL");
        root.addView(schedule);
        schedule.setOnClickListener(v -> scheduleCall());

        Button cancel = new Button(this);
        cancel.setText("CANCEL SCHEDULED CALL");
        root.addView(cancel);
        cancel.setOnClickListener(v -> cancelCall());

        setContentView(root);
    }

    EditText field(String hint) {
        EditText e = new EditText(this);
        e.setSingleLine(true);
        e.setHint(hint);
        e.setTextSize(16);
        return e;
    }

    String callerName() {
        String s = name.getText().toString().trim();
        return s.isEmpty() ? "Unknown caller" : s;
    }

    String callerNumber() {
        return number.getText().toString().trim();
    }

    void requestCall() {
        try {
            NativeCallManager.requestIncomingCall(
                this, callerName(), callerNumber());
            Toast.makeText(this, "Telecom request sent",
                Toast.LENGTH_LONG).show();
        } catch (Throwable e) {
            Toast.makeText(this, "Telecom error: " + e,
                Toast.LENGTH_LONG).show();
        }
    }

    void scheduleCall() {
        long seconds;
        try {
            seconds = Long.parseLong(delay.getText().toString());
        } catch (Exception e) {
            seconds = 0;
        }

        if (seconds < 0 || seconds > 604800) {
            Toast.makeText(this, "Invalid delay", Toast.LENGTH_SHORT).show();
            return;
        }

        getSharedPreferences("fake_call_settings",0).edit()
            .putLong("when",System.currentTimeMillis()+seconds*1000)
            .putString("scheduled_name",callerName())
            .putString("scheduled_number",callerNumber())
            .apply();

        Intent i = new Intent(this,CallAlarmReceiver.class);
        i.putExtra("name",callerName());
        i.putExtra("number",callerNumber());

        PendingIntent pi = PendingIntent.getBroadcast(
            this,77,i,PendingIntent.FLAG_UPDATE_CURRENT);

        ((AlarmManager)getSystemService(ALARM_SERVICE)).setExact(
            AlarmManager.RTC_WAKEUP,
            System.currentTimeMillis()+seconds*1000,pi);

        Toast.makeText(this,"Call scheduled",Toast.LENGTH_SHORT).show();
    }

    void cancelCall() {
        Intent i = new Intent(this,CallAlarmReceiver.class);
        PendingIntent pi = PendingIntent.getBroadcast(
            this,77,i,PendingIntent.FLAG_UPDATE_CURRENT);
        ((AlarmManager)getSystemService(ALARM_SERVICE)).cancel(pi);
        pi.cancel();
        getSharedPreferences("fake_call_settings",0).edit()
            .putLong("when",0).apply();
        Toast.makeText(this,"Schedule cancelled",Toast.LENGTH_SHORT).show();
    }
}
