package com.hyra.tiktok;
import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowManager;
import android.webkit.*;
import android.widget.FrameLayout;

public class MainActivity extends Activity {
 private WebView web;
 private final String fix = """
 (function(){
  if(window.__hyraPopupFix) return; window.__hyraPopupFix=true;
  function visible(e){if(!e)return false;let r=e.getBoundingClientRect(),s=getComputedStyle(e);return r.width>0&&r.height>0&&s.display!=='none'&&s.visibility!=='hidden';}
  function scan(){
   let t=(document.body?.innerText||'').toLowerCase();
   if(!t.includes('dapatkan pengalaman lebih lengkap di aplikasi')&&!t.includes('nikmati lebih banyak video dan fitur'))return;
   let els=[...document.querySelectorAll('button,[role="button"],[aria-label],[title],svg')].filter(visible);
   for(let e of els){let l=((e.getAttribute('aria-label')||'')+' '+(e.getAttribute('title')||'')+' '+(e.innerText||'')).trim().toLowerCase();
    if(/^(close|tutup|×|✕|x)$/.test(l)||/close|tutup/.test(l)){(e.closest('button,[role="button"]')||e).click();return;}
   }
   for(let e of els){let x=(e.innerText||e.textContent||'').trim(),r=e.getBoundingClientRect();
    if(['×','✕','X','x'].includes(x)&&r.top<innerHeight*.4&&r.width<90&&r.height<90){(e.closest('button,[role="button"]')||e).click();return;}
   }
  }
  scan();new MutationObserver(scan).observe(document.documentElement,{childList:true,subtree:true,attributes:true});setInterval(scan,1200);
 })();
 """;
 @Override public void onCreate(Bundle b){super.onCreate(b);getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
  web=new WebView(this);web.setFocusable(true);web.setFocusableInTouchMode(true);web.setOverScrollMode(View.OVER_SCROLL_NEVER);
  WebSettings s=web.getSettings();s.setJavaScriptEnabled(true);s.setDomStorageEnabled(true);s.setDatabaseEnabled(true);s.setSupportZoom(false);s.setBuiltInZoomControls(false);s.setMediaPlaybackRequiresUserGesture(true);s.setCacheMode(WebSettings.LOAD_DEFAULT);
  CookieManager.getInstance().setAcceptCookie(true);CookieManager.getInstance().setAcceptThirdPartyCookies(web,true);
  web.setWebChromeClient(new WebChromeClient());web.setWebViewClient(new WebViewClient(){
   @Override public void onPageFinished(WebView v,String u){super.onPageFinished(v,u);if(u!=null&&u.contains("tiktok.com"))v.evaluateJavascript(fix,null);}
   @Override public boolean shouldOverrideUrlLoading(WebView v,WebResourceRequest r){return false;}
  });
  setContentView(web,new FrameLayout.LayoutParams(-1,-1));web.loadUrl("https://www.tiktok.com/foryou");
 }
 @Override public boolean dispatchKeyEvent(KeyEvent e){return super.dispatchKeyEvent(e);}
 @Override public void onBackPressed(){if(web!=null&&web.canGoBack())web.goBack();else super.onBackPressed();}
 @Override protected void onDestroy(){if(web!=null){web.stopLoading();web.destroy();web=null;}super.onDestroy();}
}
