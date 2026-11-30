package com.upscconquest.app;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.widget.RemoteViews;

/** DESIGN 02 — Ethereal Frost Glass (4×2): Live Focus Timer Widget */
public class W02FrostTimerWidgetProvider extends CSEPrepWidgetBase {
    @Override
    public void onUpdate(Context context, AppWidgetManager awm, int[] ids) {
        SharedPreferences p = getPrefs(context);
        boolean running = p.getBoolean("timerRunning", false);
        int seconds = p.getInt("timerSeconds", 0);
        int goalHours = p.getInt("dailyGoalHours", 8);
        int todayMin = p.getInt("todayMinutes", 0);
        String subject = p.getString("currentSubject", "General Studies");
        int pct = Math.min(100, Math.round((todayMin * 100f) / Math.max(1, goalHours * 60)));

        for (int id : ids) {
            RemoteViews v = new RemoteViews(context.getPackageName(), R.layout.widget_w02_frost);
            v.setTextViewText(R.id.w02_status, running ? "ACTIVE FOCUS" : "READY TO FOCUS");
            v.setTextViewText(R.id.w02_goal, "GOAL " + goalHours + "h");
            v.setTextViewText(R.id.w02_display, formatTimer(seconds));
            v.setTextViewText(R.id.w02_subject, subject);
            v.setProgressBar(R.id.w02_progress, 100, pct, false);
            v.setTextViewText(R.id.w02_btn_play, running ? "❚❚" : "▶");
            v.setOnClickPendingIntent(R.id.w02_root, createDeepLinkPendingIntent(context, "focus", 20));
            v.setOnClickPendingIntent(R.id.w02_btn_play, createDeepLinkPendingIntent(context, "focus", 21));
            awm.updateAppWidget(id, v);
        }
    }
}
