package com.fordmatrix.localseva;
import android.content.Context;
import android.webkit.WebView;
import android.graphics.Color;
public final class HandshakeSplash extends WebView {
 public HandshakeSplash(Context context) {
  super(context);
  setBackgroundColor(Color.rgb(18,58,42));
  setVerticalScrollBarEnabled(false); setHorizontalScrollBarEnabled(false);
  getSettings().setJavaScriptEnabled(false);
  getSettings().setAllowFileAccess(true);
  getSettings().setAllowContentAccess(false);
  setContentDescription("LocalSeva. Connecting People. Loading.");
  loadUrl("file:///android_asset/splash.html");
 }
}
