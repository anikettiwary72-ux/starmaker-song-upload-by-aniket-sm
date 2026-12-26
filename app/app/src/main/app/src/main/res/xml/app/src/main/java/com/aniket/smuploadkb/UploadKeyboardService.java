package com.aniket.smuploadkb;

import android.graphics.Color;
import android.inputmethodservice.InputMethodService;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputConnection;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class UploadKeyboardService extends InputMethodService {

    @Override
    public View onCreateInputView() {
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(Color.parseColor("#0F172A"));
        root.setPadding(8, 10, 8, 10);

        // Header credit inside keyboard
        TextView credit = new TextView(this);
        credit.setText("StarMaker Song Upload Keyboard  •  Uploaded by 𝚨𝛈𝛊ᮀ꧊‹ᥱʈ sm");
        credit.setTextColor(Color.parseColor("#94A3B8"));
        credit.setTextSize(10);
        credit.setPadding(6, 0, 6, 8);
        root.addView(credit);

        // Row 1: Utility / Laptop keys
        LinearLayout row1 = makeRow();
        addKey(row1, "ESC", KeyEvent.KEYCODE_ESCAPE);
        addKey(row1, "TAB", KeyEvent.KEYCODE_TAB);
        addKey(row1, "←", KeyEvent.KEYCODE_DPAD_LEFT);
        addKey(row1, "↑", KeyEvent.KEYCODE_DPAD_UP);
        addKey(row1, "↓", KeyEvent.KEYCODE_DPAD_DOWN);
        addKey(row1, "→", KeyEvent.KEYCODE_DPAD_RIGHT);
        addKey(row1, "⌫", KeyEvent.KEYCODE_DEL);
        root.addView(row1);

        // Row 2: Big SPACE / NEXT LINE button for Lyrics Sync
        LinearLayout row2 = makeRow();
        Button spaceBtn = new Button(this);
        spaceBtn.setText("SPACE  /  NEXT LINE  (Lyrics Sync)");
        spaceBtn.setTextColor(Color.WHITE);
        spaceBtn.setBackgroundColor(Color.parseColor("#4F46E5"));
        spaceBtn.setTextSize(13);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, 145, 3f);
        lp.setMargins(4, 6, 4, 4);
        spaceBtn.setLayoutParams(lp);
        spaceBtn.setOnClickListener(v -> sendKey(KeyEvent.KEYCODE_SPACE));

        Button enterBtn = new Button(this);
        enterBtn.setText("ENTER ↵");
        enterBtn.setTextColor(Color.WHITE);
        enterBtn.setBackgroundColor(Color.parseColor("#1E293B"));
        LinearLayout.LayoutParams elp = new LinearLayout.LayoutParams(0, 145, 1f);
        elp.setMargins(4, 6, 4, 4);
        enterBtn.setLayoutParams(elp);
        enterBtn.setOnClickListener(v -> sendKey(KeyEvent.KEYCODE_ENTER));

        row2.addView(spaceBtn);
        row2.addView(enterBtn);
        root.addView(row2);

        return root;
    }

    private LinearLayout makeRow() {
        LinearLayout r = new LinearLayout(this);
        r.setOrientation(LinearLayout.HORIZONTAL);
        return r;
    }

    private void addKey(LinearLayout row, String label, int keyCode) {
        Button b = new Button(this);
        b.setText(label);
        b.setTextColor(Color.WHITE);
        b.setTextSize(11);
        b.setBackgroundColor(Color.parseColor("#1E293B"));
        b.setPadding(2, 2, 2, 2);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, 110, 1f);
        lp.setMargins(3, 3, 3, 3);
        b.setLayoutParams(lp);
        b.setOnClickListener(v -> sendKey(keyCode));
        row.addView(b);
    }

    private void sendKey(int keyCode) {
        InputConnection ic = getCurrentInputConnection();
        if (ic != null) {
            ic.sendKeyEvent(new KeyEvent(KeyEvent.ACTION_DOWN, keyCode));
            ic.sendKeyEvent(new KeyEvent(KeyEvent.ACTION_UP, keyCode));
        }
    }
}
