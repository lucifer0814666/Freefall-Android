package com.example.freefall;
import android.speech.tts.TextToSpeech;
import android.speech.tts.Voice;
import java.util.Locale;
final class SriVoice {
 static boolean apply(TextToSpeech t,Locale locale,int tone,boolean offline){
 if(t==null)return false;
 Voice best=null;java.util.Set<Voice> voices=t.getVoices();
 if(voices!=null)for(Voice v:voices){if(!v.getLocale().getLanguage().equals(locale.getLanguage())||(offline&&v.isNetworkConnectionRequired()))continue;if(best==null||score(v,locale)>score(best,locale))best=v;}
 if(best!=null){if(t.setVoice(best)!=TextToSpeech.SUCCESS)return false;}else{if(offline||t.setLanguage(locale)<0)return false;}
 t.setSpeechRate(tone==1?0.86f:tone==2?1.08f:0.96f);t.setPitch(tone==1?0.94f:tone==2?1.08f:1f);return true;
 }
 private static int score(Voice v,Locale locale){return v.getQuality()*10-v.getLatency()+(v.getLocale().equals(locale)?10000:0);}
}
