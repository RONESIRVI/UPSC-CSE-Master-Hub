package com.upscconquest.app;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.widget.RemoteViews;

/** DESIGN 07 — Cold Luxury (4×2 Topper Golden Rule quote card) */
public class W07LuxuryWidgetProvider extends CSEPrepWidgetBase {
    @Override
    public void onUpdate(Context context, AppWidgetManager awm, int[] ids) {
        SharedPreferences p = getPrefs(context);
        String quote = p.getString("topperQuote", "Consistency beats intensity.");

        for (int id : ids) {
            RemoteViews v = new RemoteViews(context.getPackageName(), R.layout.widget_w07_luxury);
            v.setTextViewText(R.id.w07_quote, "\u201c" + quote + "\u201d");
            v.setOnClickPendingIntent(R.id.w07_root, createDeepLinkPendingIntent(context, "pdfs", 70));
            v.setOnClickPendingIntent(R.id.w07_btn_next, createDeepLinkPendingIntent(context, "pdfs", 71));
            awm.updateAppWidget(id, v);
        }
    }
}
