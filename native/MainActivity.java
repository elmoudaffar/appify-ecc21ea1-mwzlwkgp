package com.appify.oselfit;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
  @Override
  public void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    if (getSupportActionBar() != null) getSupportActionBar().hide();
    if (getBridge() == null) return;
    WebView web = getBridge().getWebView();
    web.setBackgroundColor(Color.parseColor("#0b1416"));
    web.setOverScrollMode(View.OVER_SCROLL_NEVER);
    web.setVerticalScrollBarEnabled(false);
    web.setHorizontalScrollBarEnabled(false);
    web.getSettings().setTextZoom(100);
  }
}
