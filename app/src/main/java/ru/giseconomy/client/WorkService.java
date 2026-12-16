package ru.giseconomy.client;
import android.app.*;import android.content.*;import android.os.*;
public class WorkService extends Service {
 static MainActivity owner;
 public IBinder onBind(Intent i){return null;}
 public int onStartCommand(Intent i,int flags,int id){
 if(i!=null&&"STOP".equals(i.getAction())){if(owner!=null)owner.stop("Остановлено");stopSelf();return START_NOT_STICKY;}
 NotificationManager nm=getSystemService(NotificationManager.class);
 if(Build.VERSION.SDK_INT>=26)nm.createNotificationChannel(new NotificationChannel("work","Работа ГИС",NotificationManager.IMPORTANCE_LOW));
 PendingIntent open=PendingIntent.getActivity(this,0,new Intent(this,MainActivity.class),PendingIntent.FLAG_IMMUTABLE|PendingIntent.FLAG_UPDATE_CURRENT);
 PendingIntent stop=PendingIntent.getService(this,1,new Intent(this,WorkService.class).setAction("STOP"),PendingIntent.FLAG_IMMUTABLE);
 Notification.Builder b=Build.VERSION.SDK_INT>=26?new Notification.Builder(this,"work"):new Notification.Builder(this);
 startForeground(1,b.setSmallIcon(android.R.drawable.ic_popup_sync).setContentTitle("ГИС Экономика").setContentText("Выполняются переходы").setContentIntent(open).setOngoing(true).addAction(android.R.drawable.ic_media_pause,"Стоп",stop).build());return START_NOT_STICKY;
 }
 public void onTaskRemoved(Intent i){if(owner!=null)owner.exit();stopSelf();super.onTaskRemoved(i);}
}