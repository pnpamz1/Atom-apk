package com.learn.atom;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.JavascriptInterface;
import android.speech.tts.TextToSpeech;
import java.util.Locale;
public class MainActivity extends Activity {
 private TextToSpeech tts;
 private WebView web;
 @Override public void onCreate(Bundle b){super.onCreate(b);
  web=new WebView(this); setContentView(web);
  web.getSettings().setJavaScriptEnabled(true); web.getSettings().setDomStorageEnabled(true);
  web.setWebViewClient(new WebViewClient()); web.addJavascriptInterface(new VoiceBridge(),"AndroidBridge");
  tts=new TextToSpeech(this,status->{if(status==TextToSpeech.SUCCESS){int r=tts.setLanguage(new Locale("hi","IN"));tts.setSpeechRate(0.88f);}});
  web.loadUrl("file:///android_asset/index.html");
 }
 private class VoiceBridge{
  @JavascriptInterface public void speak(String text){runOnUiThread(()->{if(tts!=null){tts.setLanguage(new Locale("hi","IN"));tts.speak(text,TextToSpeech.QUEUE_FLUSH,null,"lesson");}});}
  @JavascriptInterface public void stop(){runOnUiThread(()->{if(tts!=null)tts.stop();});}
 }
 @Override public void onBackPressed(){if(web!=null&&web.canGoBack())web.goBack();else super.onBackPressed();}
 @Override protected void onDestroy(){if(tts!=null){tts.stop();tts.shutdown();}super.onDestroy();}
}