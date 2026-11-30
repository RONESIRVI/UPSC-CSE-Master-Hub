package com.upscconquest.app;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.widget.RemoteViews;

/** DESIGN 08 — Native App Light (2×2 Health + 2×2 Weak Alert + 4×1 Action Dock) */
public class W08NativeLightWidgetProvider extends CSEPrepWidgetBase {
    @Override
    public void onUpdate(Context context, AppWidgetManager awm, int[] ids) {
        SharedPreferences p = getPrefs(context);
        int health = p.getInt("healthPercent", 0);
        int revDue = p.getInt("revisionDueCount", 0);
        String weakArea = p.getString("weakAreaSubject", "Economy");

        for (int id : ids) {
            RemoteViews v = new RemoteViews(context.getPackageName(), R.layout.widget_w08_light);
            v.setTextViewText(R.id.w08_health_pct, health + "%");
            v.setTextViewText(R.id.w08_weak_area, weakArea);
            v.setTextViewText(R.id.w08_rev_due, revDue + " Topics Due");
            v.setOnClickPendingIntent(R.id.w08_root, createDeepLinkPendingIntent(context, "home", 80));
            v.setOnClickPendingIntent(R.id.w08_btn_start, createDeepLinkPendingIntent(context, "focus", 81));
            v.setOnClickPendingIntent(R.id.w08_btn_pdfs, createDeepLinkPendingIntent(context, "pdfs", 82));
            v.setOnClickPendingIntent(R.id.w08_btn_maps, createDeepLinkPendingIntent(context, "mindmaps", 83));
            v.setOnClickPendingIntent(R.id.w08_btn_ocr, createDeepLinkPendingIntent(context, "ocr", 84));
            awm.updateAppWidget(id, v);
        }
    }
}
