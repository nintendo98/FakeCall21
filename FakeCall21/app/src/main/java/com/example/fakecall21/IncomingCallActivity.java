package com.example.fakecall21;

import android.app.Activity;
import android.app.NotificationManager;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.view.Gravity;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class IncomingCallActivity extends Activity {
    private int dp(float v) { return (int)(v*getResources().getDisplayMetrics().density+0.5f); }
    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_SHOW_WHEN_LOCKED|WindowManager.LayoutParams.FLAG_TURN_SCREEN_ON|WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON|WindowManager.LayoutParams.FLAG_DISMISS_KEYGUARD);
        ((NotificationManager)getSystemService(Context.NOTIFICATION_SERVICE)).cancel(78);
        String name=getIntent().getStringExtra("name"); String number=getIntent().getStringExtra("number"); if(name==null)name="Unknown caller"; if(number==null)number="";
        final String callerName = name;
        LinearLayout root=new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL); root.setGravity(Gravity.CENTER); root.setPadding(dp(28),dp(30),dp(28),dp(30)); root.setBackgroundColor(Color.rgb(25,43,59));
        TextView label=new TextView(this); label.setText("INCOMING CALL"); label.setTextSize(14); label.setTextColor(Color.LTGRAY); label.setGravity(Gravity.CENTER); root.addView(label);
        TextView avatar=new TextView(this); avatar.setText("●"); avatar.setTextSize(72); avatar.setTextColor(Color.rgb(130,177,211)); avatar.setGravity(Gravity.CENTER); LinearLayout.LayoutParams ap=new LinearLayout.LayoutParams(-1,dp(145)); root.addView(avatar,ap);
        TextView caller=new TextView(this); caller.setText(name); caller.setTextSize(30); caller.setTextColor(Color.WHITE); caller.setGravity(Gravity.CENTER); root.addView(caller);
        TextView phone=new TextView(this); phone.setText(number); phone.setTextSize(17); phone.setTextColor(Color.LTGRAY); phone.setGravity(Gravity.CENTER); LinearLayout.LayoutParams pp=new LinearLayout.LayoutParams(-1,-2); pp.topMargin=dp(8); pp.bottomMargin=dp(65); root.addView(phone,pp);
        Button answer=new Button(this); answer.setText("ANSWER (SIMULATED)"); answer.setTextColor(Color.WHITE); answer.setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.rgb(39,166,92))); root.addView(answer,new LinearLayout.LayoutParams(-1,dp(58)));
        LinearLayout.LayoutParams dpb=new LinearLayout.LayoutParams(-1,dp(58)); dpb.topMargin=dp(14);
        Button decline=new Button(this); decline.setText("DECLINE"); decline.setTextColor(Color.WHITE); decline.setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.rgb(205,64,64))); root.addView(decline,dpb);
        answer.setOnClickListener(v -> showConnected(root, callerName));
        decline.setOnClickListener(v->finish());
        setContentView(root);
    }
    private void showConnected(LinearLayout root,String name) {
        root.removeAllViews(); TextView t=new TextView(this); t.setText("SIMULATED CALL\n\nConnected to "+name+"\n\nNo real call is taking place."); t.setTextSize(22); t.setTextColor(Color.WHITE); t.setGravity(Gravity.CENTER); root.addView(t,new LinearLayout.LayoutParams(-1,0,1));
        Button end=new Button(this); end.setText("END CALL"); end.setTextColor(Color.WHITE); end.setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.rgb(205,64,64))); root.addView(end,new LinearLayout.LayoutParams(-1,dp(58))); end.setOnClickListener(v->finish());
    }
}
