package com.aniket.smuploadkb;

import android.app.Activity;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.view.Gravity;
import android.view.inputmethod.InputMethodManager;
import android.webkit.CookieManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {

    private static final String CHANNEL_ID = "sm_upload_kb_channel";
    private static final int NOTIF_ID = 101;
    private WebView webView;
    private NotificationManager nm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        nm = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(Color.parseColor("#0F172A"));

        // Top Bar: Title + Enable/Disable Switch
        LinearLayout header = new LinearLayout(this);
        header.setOrientation(LinearLayout.HORIZONTAL);
        header.setGravity(Gravity.CENTER_VERTICAL);
        header.setPadding(16, 12, 16, 12);
        header.setBackgroundColor(Color.parseColor("#1E293B"));

        TextView title = new TextView(this);
        title.setText("StarMaker Song Upload Keyboard");
        title.setTextColor(Color.WHITE);
        title.setTextSize(14);
        LinearLayout.LayoutParams titleLp = new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
        title.setLayoutParams(titleLp);

        Switch notifSwitch = new Switch(this);
        notifSwitch.setText("Notif ");
        notifSwitch.setTextColor(Color.parseColor("#CBD5E1"));
        notifSwitch.setChecked(false);
        notifSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                showPermanentNotification();
                Toast.makeText(this, "Keyboard Notification ENABLED", Toast.LENGTH_SHORT).show();
            } else {
                hidePermanentNotification();
                Toast.makeText(this, "Keyboard Notification DISABLED", Toast.LENGTH_SHORT).show();
            }
        });

        header.addView(title);
        header.addView(notifSwitch);

        // Action Buttons Row
        LinearLayout controls = new LinearLayout(this);
        controls.setOrientation(LinearLayout.HORIZONTAL);
        controls.setPadding(8, 8, 8, 8);
        controls.setBackgroundColor(Color.parseColor("#0F172A"));

        Button btnEnable = makeBtn("Enable / Disable KB");
        Button btnSwitch = makeBtn("Choose KB");
        Button btnOpenKB = makeBtn("Open KB");

        controls.addView(btnEnable);
        controls.addView(btnSwitch);
        controls.addView(btnOpenKB);

        // StarMaker Song Upload WebView
        webView = new WebView(this);
        LinearLayout.LayoutParams webLp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f);
        webView.setLayoutParams(webLp);

        WebSettings ws = webView.getSettings();
        ws.setJavaScriptEnabled(true);
        ws.setDomStorageEnabled(true);
        ws.setDatabaseEnabled(true);
        ws.setUserAgentString("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36");

        CookieManager.getInstance().setAcceptCookie(true);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            CookieManager.getInstance().setAcceptThirdPartyCookies(webView, true);
        }

        webView.setWebViewClient(new WebViewClient());
        webView.loadUrl("https://www.starmakerstudios.com/tune/upload");

        // Bottom Credit Bar
        TextView footer = new TextView(this);
        footer.setText("Uploaded by 𝚨𝛈𝛊ᮀ꧊‹ᥱʈ sm");
        footer.setTextColor(Color.parseColor("#94A3B8"));
        footer.setTextSize(11);
        footer.setGravity(Gravity.CENTER);
        footer.setPadding(8, 8, 8, 8);
        footer.setBackgroundColor(Color.parseColor("#1E293B"));

        // Button Actions
        btnEnable.setOnClickListener(v -> startActivity(new Intent(Settings.ACTION_INPUT_METHOD_SETTINGS)));
        btnSwitch.setOnClickListener(v -> {
            InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
            if (imm != null) imm.showInputMethodPicker();
        });
        btnOpenKB.setOnClickListener(v -> forceOpenKeyboard());

        root.addView(header);
        root.addView(controls);
        root.addView(webView);
        root.addView(footer);
        setContentView(root);

        if ("OPEN_KB".equals(getIntent().getAction())) {
            forceOpenKeyboard();
        }
    }

    private Button makeBtn(String text) {
        Button b = new Button(this);
        b.setText(text);
        b.setTextColor(Color.WHITE);
        b.setTextSize(10);
        b.setBackgroundColor(Color.parseColor("#4F46E5"));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
        lp.setMargins(4, 0, 4, 0);
        b.setLayoutParams(lp);
        return b;
    }

    private void forceOpenKeyboard() {
        InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
        if (imm != null) {
            imm.toggleSoftInput(InputMethodManager.SHOW_FORCED, 0);
        }
    }

    private void showPermanentNotification() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel ch = new NotificationChannel(
                    CHANNEL_ID, "StarMaker Keyboard Shortcut", NotificationManager.IMPORTANCE_LOW);
            nm.createNotificationChannel(ch);
        }

        Intent intent = new Intent(this, MainActivity.class);
        intent.setAction("OPEN_KB");
        PendingIntent pi = PendingIntent.getActivity(this, 0, intent,
                Build.VERSION.SDK_INT >= Build.VERSION_CODES.M ? PendingIntent.FLAG_IMMUTABLE : 0);

        Notification.Builder nb = Build.VERSION.SDK_INT >= Build.VERSION_CODES.O
                ? new Notification.Builder(this, CHANNEL_ID)
                : new Notification.Builder(this);

        nb.setContentTitle("StarMaker Song Upload Keyboard")
                .setContentText("Tap to open keyboard • Uploaded by 𝚨𝛈𝛊ᮀ꧊‹ᥱʈ sm")
                .setSmallIcon(android.R.drawable.ic_menu_edit)
                .setOngoing(true)
                .setContentIntent(pi);

        nm.notify(NOTIF_ID, nb.build());
    }

    private void hidePermanentNotification() {
        if (nm != null) {
            nm.cancel(NOTIF_ID);
        }
    }

    @Override
    public void onBackPressed() {
        if (webView != null && webView.canGoBack()) {
            webView.goBack();
        } else {
            super.onBackPressed();
        }
    }
}
