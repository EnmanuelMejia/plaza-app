package dev.plazadelaluna.app;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;

import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Fix wave 2026-10-26 (audit P-1): the shell drew edge-to-edge with
        // no top inset, so the site's fixed sargassum banner rendered inside
        // the system status bar. View padding does not move Chromium's
        // layout viewport (position:fixed still anchors to the full view),
        // so apply the system-bar insets as MARGINS on the WebView: the
        // view itself shrinks and every web element — fixed ones included —
        // starts below the status bar and clears the gesture/nav bar.
        // The window background matches the banner's dark teal so the strip
        // behind the status bar reads as part of the chrome.
        getWindow().getDecorView().setBackgroundColor(Color.parseColor("#0C3B3C"));
        final View webView = getBridge().getWebView();
        webView.setBackgroundColor(Color.parseColor("#0C3B3C"));
        ViewCompat.setOnApplyWindowInsetsListener(webView, (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            ViewGroup.MarginLayoutParams lp = (ViewGroup.MarginLayoutParams) v.getLayoutParams();
            lp.topMargin = bars.top;
            lp.bottomMargin = bars.bottom;
            lp.leftMargin = bars.left;
            lp.rightMargin = bars.right;
            v.setLayoutParams(lp);
            return WindowInsetsCompat.CONSUMED;
        });
        ViewCompat.requestApplyInsets(webView);
    }
}
