package ru.hgikvt.deviceexit;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

public class MainActivity extends Activity {
  private int dp(float v) { return (int)(v * getResources().getDisplayMetrics().density + .5f); }
  private GradientDrawable bg(int color, int radius) {
    GradientDrawable d = new GradientDrawable(); d.setColor(color); d.setCornerRadius(dp(radius)); return d;
  }
  private TextView text(String value, int size, int color, boolean bold) {
    TextView t = new TextView(this); t.setText(value); t.setTextSize(size); t.setTextColor(color);
    if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
    t.setGravity(Gravity.CENTER_VERTICAL); return t;
  }
  @Override public void onCreate(Bundle saved) {
    super.onCreate(saved);
    getWindow().setStatusBarColor(Color.rgb(10,12,17));
    getWindow().setNavigationBarColor(Color.rgb(10,12,17));
    getWindow().getDecorView().setSystemUiVisibility(0);
    final int white=Color.rgb(244,246,250), muted=Color.rgb(164,173,189), accent=Color.rgb(122,166,255), panel=Color.rgb(23,27,36);

    ScrollView scroll = new ScrollView(this); scroll.setFillViewport(true); scroll.setBackgroundColor(Color.rgb(10,12,17));
    LinearLayout root = new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL); root.setPadding(dp(24),dp(30),dp(24),dp(24));
    scroll.addView(root);

    TextView mark = text("SECURE  /  GOOGLE ACCOUNT", 12, accent, true); mark.setLetterSpacing(.08f);
    root.addView(mark, new LinearLayout.LayoutParams(-1, dp(32)));
    TextView title = text("Устройства\nаккаунта", 34, white, true); title.setGravity(Gravity.CENTER_VERTICAL); title.setLineSpacing(dp(4),1f);
    LinearLayout.LayoutParams tlp = new LinearLayout.LayoutParams(-1, -2); tlp.topMargin=dp(22); root.addView(title,tlp);
    TextView intro = text("Проверь, где выполнен вход в Google, и заверши незнакомые сеансы.", 16, muted, false); intro.setLineSpacing(dp(5),1f);
    LinearLayout.LayoutParams ilp=new LinearLayout.LayoutParams(-1,-2); ilp.topMargin=dp(14); root.addView(intro,ilp);

    LinearLayout card=new LinearLayout(this); card.setOrientation(LinearLayout.VERTICAL); card.setPadding(dp(18),dp(17),dp(18),dp(17)); card.setBackground(bg(panel,20));
    LinearLayout.LayoutParams clp=new LinearLayout.LayoutParams(-1,-2); clp.topMargin=dp(30); root.addView(card,clp);
    TextView ct=text("Как это работает",17,white,true); card.addView(ct);
    TextView body=text("Откроется официальная страница Google. Выбери устройство или сеанс и нажми «Выйти». Решение о выходе подтверждается на стороне Google.",15,muted,false); body.setLineSpacing(dp(5),1f);
    LinearLayout.LayoutParams blp=new LinearLayout.LayoutParams(-1,-2); blp.topMargin=dp(10); card.addView(body,blp);

    LinearLayout safe=new LinearLayout(this); safe.setOrientation(LinearLayout.VERTICAL); safe.setPadding(dp(18),dp(17),dp(18),dp(17)); safe.setBackground(bg(Color.rgb(25,37,32),20));
    LinearLayout.LayoutParams slp=new LinearLayout.LayoutParams(-1,-2); slp.topMargin=dp(14); root.addView(safe,slp);
    safe.addView(text("🔒  Безопасно",16,Color.rgb(166,232,190),true));
    TextView sb=text("Приложение не просит пароль, не читает список устройств и не хранит данные входа. Вход и управление выполняются только на сайте Google.",14,Color.rgb(190,211,198),false); sb.setLineSpacing(dp(4),1f);
    LinearLayout.LayoutParams sblp=new LinearLayout.LayoutParams(-1,-2); sblp.topMargin=dp(8); safe.addView(sb,sblp);

    Button open=new Button(this); open.setText("Открыть устройства Google  →"); open.setTextSize(16); open.setTextColor(Color.rgb(10,18,31)); open.setAllCaps(false); open.setTypeface(Typeface.DEFAULT,Typeface.BOLD); open.setBackground(bg(accent,16));
    LinearLayout.LayoutParams olp=new LinearLayout.LayoutParams(-1,dp(58)); olp.topMargin=dp(24); root.addView(open,olp);
    open.setOnClickListener(v -> { Intent i=new Intent(Intent.ACTION_VIEW, Uri.parse("https://myaccount.google.com/device-activity")); startActivity(i); });

    TextView note=text("Важно: некоторые устройства могут отображаться несколькими сеансами. Для полного выхода проверь все сеансы с этим названием.",13,muted,false); note.setLineSpacing(dp(4),1f);
    LinearLayout.LayoutParams nlp=new LinearLayout.LayoutParams(-1,-2); nlp.topMargin=dp(18); root.addView(note,nlp);
    setContentView(scroll);
  }
}
