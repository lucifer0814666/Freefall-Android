package com.example.freefall;
import android.app.*; import android.content.*; import android.os.*; import android.speech.*; import android.speech.tts.TextToSpeech; import java.util.*;
public class ListeningService extends Service implements RecognitionListener {
 private SpeechRecognizer recognizer; private TextToSpeech tts; private boolean ready,active; private int errors; private final Handler handler=new Handler(Looper.getMainLooper());
 @Override public IBinder onBind(Intent i){return null;}
 @Override public int onStartCommand(Intent i,int flags,int id){
 if(i!=null&&"STOP".equals(i.getAction())){stopSelf();return START_NOT_STICKY;}
 if(active)return START_NOT_STICKY;
 NotificationManager nm=getSystemService(NotificationManager.class);nm.createNotificationChannel(new NotificationChannel("listen","Freefall listening",NotificationManager.IMPORTANCE_LOW));
 PendingIntent stop=PendingIntent.getService(this,1,new Intent(this,ListeningService.class).setAction("STOP"),PendingIntent.FLAG_IMMUTABLE);
 PendingIntent open=PendingIntent.getActivity(this,2,new Intent(this,MainActivity.class),PendingIntent.FLAG_IMMUTABLE);
 startForeground(10,new Notification.Builder(this,"listen").setSmallIcon(android.R.drawable.ic_btn_speak_now).setContentTitle("Freefall background mode").setContentText("Offline microphone listening • tap Stop to end").setOngoing(true).setContentIntent(open).addAction(new Notification.Action.Builder(null,"Stop",stop).build()).build());
 if(Build.VERSION.SDK_INT<31||!SpeechRecognizer.isOnDeviceRecognitionAvailable(this)){stopSelf();return START_NOT_STICKY;}
 active=true;tts=new TextToSpeech(this,s->{ready=s==TextToSpeech.SUCCESS;});recognizer=SpeechRecognizer.createOnDeviceSpeechRecognizer(this);recognizer.setRecognitionListener(this);listen();return START_NOT_STICKY;}
 private void listen(){if(!active)return;try{Intent i=new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);i.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL,RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);i.putExtra(RecognizerIntent.EXTRA_LANGUAGE,"en-IN");i.putExtra(RecognizerIntent.EXTRA_PREFER_OFFLINE,true);recognizer.startListening(i);}catch(Exception e){stopSelf();}}
 private void later(long ms){if(active)handler.postDelayed(this::listen,ms);}
 @Override public void onResults(Bundle b){errors=0;ArrayList<String> a=b.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION);String s=a==null||a.isEmpty()?"":a.get(0).toLowerCase(Locale.ROOT).trim();if(s.startsWith("hey freefall")){String cmd=s.substring(12).trim().replaceFirst("^[, ]+","");if(cmd.equals("stop background mode")||cmd.equals("stop")){stopSelf();return;}String reply=cmd.equals("time")||cmd.equals("what time is it")?java.text.DateFormat.getTimeInstance().format(new Date()):cmd.isEmpty()?"I am listening":"Open Freefall for more commands";if(ready)tts.speak(reply,TextToSpeech.QUEUE_FLUSH,null,"background");later(3500);}else later(350);}
 @Override public void onError(int e){if(e==SpeechRecognizer.ERROR_INSUFFICIENT_PERMISSIONS||e==SpeechRecognizer.ERROR_LANGUAGE_NOT_SUPPORTED||e==SpeechRecognizer.ERROR_LANGUAGE_UNAVAILABLE||++errors>12){stopSelf();return;}later(e==SpeechRecognizer.ERROR_NO_MATCH||e==SpeechRecognizer.ERROR_SPEECH_TIMEOUT?500:2000);}
 @Override public void onReadyForSpeech(Bundle b){} @Override public void onBeginningOfSpeech(){} @Override public void onRmsChanged(float f){} @Override public void onBufferReceived(byte[] b){} @Override public void onEndOfSpeech(){} @Override public void onPartialResults(Bundle b){} @Override public void onEvent(int e,Bundle b){}
 @Override public void onDestroy(){active=false;handler.removeCallbacksAndMessages(null);if(recognizer!=null){recognizer.cancel();recognizer.destroy();}if(tts!=null)tts.shutdown();stopForeground(STOP_FOREGROUND_REMOVE);super.onDestroy();}
}