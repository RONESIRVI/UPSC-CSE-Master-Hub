package com.upscconquest.app;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.widget.RemoteViews;
import java.util.Locale;

/** DESIGN 01 — Imperial Obsidian & Gold (4×2): Health ring + Today + Streak + Focus button */
public class W01ImperialWidgetProvider extends CSEPrepWidgetBase {
    @Override
    public void onUpdate(Context context, AppWidgetManager awm, int[] ids) {
        SharedPreferences p = getPrefs(context);
        int health = p.getInt("healthPercent", 0);
        int todayMin = p.getInt("todayMinutes", 0);
        int streak = p.getInt("studyStreak", 0);
        int daysToPrelims = p.getInt("daysToPrelims", 0);
        String nextTopic = p.getString("nextRevisionTopic", "Fundamental Rights");
        int revDue = p.getInt("revisionDueCount", 0);

        for (int id : ids) {
            RemoteViews v = new RemoteViews(context.getPackageName(), R.layout.widget_w01_imperial);
            v.setTextViewText(R.id.w01_prelims, daysToPrelims + "d Prelims");
            v.setTextViewText(R.id.w01_health_pct, health + "%");
            v.setTextViewText(R.id.w01_today, formatMinutes(todayMin));
            v.setTextViewText(R.id.w01_streak, streak + " Days");
            String topic = revDue > 0 ? "Due: " + nextTopic : "Next: " + nextTopic;
            v.setTextViewText(R.id.w01_next_topic, topic);
            v.setOnClickPendingIntent(R.id.w01_root, createDeepLinkPendingIntent(context, "home", 10));
            v.setOnClickPendingIntent(R.id.w01_btn_focus, createDeepLinkPendingIntent(context, "focus", 11));
            awm.updateAppWidget(id, v);
        }
    }
}
