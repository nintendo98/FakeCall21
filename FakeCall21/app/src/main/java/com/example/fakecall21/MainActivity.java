package com.example.fakecall21;

import android.app.Activity;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private EditText callerName, callerNumber, delay;
    private static final String PREFS = "fake_call_settings";

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(Color.rgb(16,42,67));
        getWindow().setNavigationBarColor(Color.rgb(16,42,67));
        buildScreen();
    }

    private int dp(float v) { return (int)(v * getResources().getDisplayMetrics().density + 0.5f); }
    private TextView text(String value, int size, int color) {
        TextView t = new TextView(this); t.setText(value); t.setTextSize(size); t.setTextColor(color); return t;
    }
    private void buildScreen() {
        LinearLayout root = new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(22), dp(24), dp(22), dp(20)); root.setBackgroundColor(Color.rgb(244,247,250));
        TextView title = text("Fake Call", 30, Color.rgb(16,42,67)); title.setTypeface(null, 1);
        root.addView(title);
        TextView subtitle = text("Create a simulated incoming call", 15, Color.DKGRAY);
        LinearLayout.LayoutParams sp = new LinearLayout.LayoutParams(-1, -2); sp.bottomMargin = dp(24); root.addView(subtitle, sp);

        callerName = field("Caller name"); callerNumber = field("Phone number"); delay = field("Start in seconds (0 = now)"); delay.setInputType(2);
        android.content.SharedPreferences prefs = getSharedPreferences(PREFS, MODE_PRIVATE);
        callerName.setText(prefs.getString("name", "Alex Morgan")); callerNumber.setText(prefs.getString("number", "+1 555 010 2020")); delay.setText("10");
        root.addView(label("CALLER DETAILS")); root.addView(callerName); root.addView(callerNumber);
        root.addView(label("SCHEDULE")); root.addView(delay);

        Button start = button("SCHEDULE FAKE CALL", Color.rgb(21,119,196));
        start.setOnClickListener(new View.OnClickListener() { @Override public void onClick(View v) { schedule(false); } });
        root.addView(start, buttonParams());
        Button now = button("CALL NOW", Color.rgb(38,166,91));
        now.setOnClickListener(new View.OnClickListener() { @Override public void onClick(View v) { schedule(true); } });
        root.addView(now, buttonParams());
        Button cancel = button("CANCEL SCHEDULED CALL", Color.rgb(90,103,115));
        cancel.setOnClickListener(new View.OnClickListener() { @Override public void onClick(View v) { cancelAlarm(); } });
        root.addView(cancel, buttonParams());
        TextView note = text("This app simulates a call on this device. It does not place or receive real telephone calls.", 13, Color.GRAY);
        LinearLayout.LayoutParams np = new LinearLayout.LayoutParams(-1, -2); np.topMargin = dp(18); root.addView(note, np);
        setContentView(root);
    }
    private TextView label(String s) { TextView t = text(s, 12, Color.rgb(80,98,112)); t.setTypeface(null,1); LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1,-2); p.topMargin=dp(15); p.bottomMargin=dp(6); return t; }
    private EditText field(String hint) { EditText e = new EditText(this); e.setSingleLine(true); e.setTextSize(16); e.setHint(hint); e.setPadding(dp(12),0,dp(12),0); e.setBackgroundColor(Color.WHITE); e.setMinimumHeight(dp(52)); LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,dp(52)); p.bottomMargin=dp(8); e.setLayoutParams(p); return e; }
    private Button button(String s, int color) { Button b=new Button(this); b.setText(s); b.setTextColor(Color.WHITE); b.setTextSize(14); b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(color)); return b; }
    private LinearLayout.LayoutParams buttonParams() { LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,dp(54)); p.topMargin=dp(10); return p; }
    private void schedule(boolean immediate) {
        String name=callerName.getText().toString().trim(); String number=callerNumber.getText().toString().trim();
        if (name.length()==0) name="Unknown caller";
        long seconds=0; try { seconds=Long.parseLong(delay.getText().toString().trim()); } catch(Exception ignored) {}
        if (seconds<0) seconds=0; if (seconds>604800) { Toast.makeText(this,"Choose a delay under 7 days",Toast.LENGTH_LONG).show(); return; }
        getSharedPreferences(PREFS,MODE_PRIVATE).edit().putString("name",name).putString("number",number).putString("scheduled_name",name).putString("scheduled_number",number).putLong("when",System.currentTimeMillis()+(immediate?0:seconds*1000)).apply();
        if (immediate) { Intent i=new Intent(this,IncomingCallActivity.class); i.putExtra("name",name); i.putExtra("number",number); startActivity(i); }
        else {
            Intent i=new Intent(this,CallAlarmReceiver.class); i.putExtra("name",name); i.putExtra("number",number);
            PendingIntent pi=PendingIntent.getBroadcast(this,77,i,PendingIntent.FLAG_UPDATE_CURRENT);
            AlarmManager am=(AlarmManager)getSystemService(Context.ALARM_SERVICE); am.setExact(AlarmManager.RTC_WAKEUP,System.currentTimeMillis()+seconds*1000,pi);
            Toast.makeText(this,"Fake call scheduled in "+seconds+" seconds",Toast.LENGTH_LONG).show();
        }
    }
    private void cancelAlarm() {
        Intent i=new Intent(this,CallAlarmReceiver.class); PendingIntent pi=PendingIntent.getBroadcast(this,77,i,PendingIntent.FLAG_UPDATE_CURRENT);
        ((AlarmManager)getSystemService(ALARM_SERVICE)).cancel(pi); pi.cancel(); getSharedPreferences(PREFS,MODE_PRIVATE).edit().putLong("when",0).apply();
        Toast.makeText(this,"Scheduled call cancelled",Toast.LENGTH_SHORT).show();
    }
}
