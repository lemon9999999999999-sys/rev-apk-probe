package com.probe.hello;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

public class Main extends Activity {
  @Override protected void onCreate(Bundle b) {
    super.onCreate(b);
    TextView t = new TextView(this);
    t.setText("rev build probe OK");
    t.setTextSize(24);
    setContentView(t);
  }
}