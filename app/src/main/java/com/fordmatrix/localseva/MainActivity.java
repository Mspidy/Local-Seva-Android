package com.fordmatrix.localseva;
import android.app.*; import android.os.*; import android.content.*; import android.net.Uri; import android.webkit.*; import android.widget.*;
public class MainActivity extends Activity {
 WebView web; ValueCallback<Uri[]> upload; final String HOME="https://localseva.fordmatrix.com/";
 @Override public void onCreate(Bundle b){super.onCreate(b); web=new WebView(this); setContentView(web); web.getSettings().setJavaScriptEnabled(true); web.getSettings().setDomStorageEnabled(true); web.getSettings().setAllowFileAccess(false); web.getSettings().setAllowContentAccess(true); CookieManager.getInstance().setAcceptCookie(true); web.setWebViewClient(new WebViewClient(){ @Override public boolean shouldOverrideUrlLoading(WebView v, WebResourceRequest r){ Uri u=r.getUrl(); if("https".equals(u.getScheme())) return false; if("http".equals(u.getScheme())||"file".equals(u.getScheme())||"javascript".equals(u.getScheme())) return true; try {startActivity(new Intent(Intent.ACTION_VIEW,u));}catch(Exception e){Toast.makeText(MainActivity.this,"No compatible app found",Toast.LENGTH_SHORT).show();}return true;} });
 web.setWebChromeClient(new WebChromeClient(){@Override public boolean onShowFileChooser(WebView w,ValueCallback<Uri[]> cb,FileChooserParams p){if(upload!=null)upload.onReceiveValue(null);upload=cb;try{startActivityForResult(p.createIntent(),42);}catch(Exception e){upload.onReceiveValue(null);upload=null;}return true;}}); if(b==null)web.loadUrl(HOME);else web.restoreState(b); }
 @Override protected void onActivityResult(int r,int c,Intent d){super.onActivityResult(r,c,d);if(r==42&&upload!=null){upload.onReceiveValue(WebChromeClient.FileChooserParams.parseResult(c,d));upload=null;}}
 @Override protected void onSaveInstanceState(Bundle b){web.saveState(b);super.onSaveInstanceState(b);}
 @Override public void onBackPressed(){if(web.canGoBack())web.goBack();else super.onBackPressed();}
}
