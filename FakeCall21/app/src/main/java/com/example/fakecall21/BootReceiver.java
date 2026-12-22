package com.example.fakecall21;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public class BootReceiver extends BroadcastReceiver {
    @Override public void onReceive(Context context, Intent ignored) {
        android.content.SharedPreferences p=context.getSharedPreferences("fake_call_settings",Context.MODE_PRIVATE);
        long when=p.getLong("when",0); if(when<=System.currentTimeMillis()) return;
        Intent i=new Intent(context,CallAlarmReceiver.class); i.putExtra("name",p.getString("scheduled_name","Unknown caller")); i.putExtra("number",p.getString("scheduled_number",""));
        PendingIntent pi=PendingIntent.getBroadcast(context,77,i,PendingIntent.FLAG_UPDATE_CURRENT);
        ((AlarmManager)context.getSystemService(Context.ALARM_SERVICE)).setExact(AlarmManager.RTC_WAKEUP,when,pi);
    }
}
