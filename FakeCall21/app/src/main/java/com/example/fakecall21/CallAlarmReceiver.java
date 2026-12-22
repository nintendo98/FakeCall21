package com.example.fakecall21;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;

public class CallAlarmReceiver extends BroadcastReceiver {
    @Override public void onReceive(Context context, Intent intent) {
        String name=intent.getStringExtra("name"); String number=intent.getStringExtra("number");
        if (name==null) name="Unknown caller"; if (number==null) number="";
        Intent call=new Intent(context,IncomingCallActivity.class); call.putExtra("name",name); call.putExtra("number",number);
        call.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK|Intent.FLAG_ACTIVITY_CLEAR_TOP);
        PendingIntent full=PendingIntent.getActivity(context,78,call,PendingIntent.FLAG_UPDATE_CURRENT);
        Notification.Builder b=new Notification.Builder(context).setSmallIcon(android.R.drawable.sym_call_incoming)
                .setContentTitle("Incoming call").setContentText(name).setCategory(Notification.CATEGORY_CALL)
                .setPriority(Notification.PRIORITY_MAX).setAutoCancel(true).setContentIntent(full).setFullScreenIntent(full,true);
        Notification n=b.build(); n.flags|=Notification.FLAG_INSISTENT|Notification.FLAG_NO_CLEAR;
        ((NotificationManager)context.getSystemService(Context.NOTIFICATION_SERVICE)).notify(78,n);
        context.getSharedPreferences("fake_call_settings",Context.MODE_PRIVATE).edit().putLong("when",0).apply();
    }
}
