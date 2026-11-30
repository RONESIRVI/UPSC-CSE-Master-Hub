package com.upscconquest.app;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.widget.RemoteViews;

/** DESIGN 06 — Aurora Zen (4×1 Pomodoro Pill + 2×2 Prelims Countdown + 2×2 Weekly Goal) */
public class W06AuroraWidgetProvider extends CSEPrepWidgetBase {
    @Override
    public void onUpdate(Context context, AppWidgetManager awm, int[] ids) {
        SharedPreferences p = getPrefs(context);
        boolean timerRunning = p.getBoolean("timerRunning", false);
        int timerSeconds = p.getInt("timerSeconds", 0);
        String currentSubject = p.getString("currentSubject", "General Studies");
        int daysToPrelims = p.getInt("daysToPrelims", 0);
        int todayMin = p.getInt("todayMinutes", 0);
        int dailyGoalHours = p.getInt("dailyGoalHours", 8);
        int goalMin = Math.max(1, dailyGoalHours * 60);
        int weeklyPct = Math.min(100, Math.round(todayMin * 100f / goalMin));
        String timerLabel = timerRunning ? formatTimer(timerSeconds) : "Tap to Start";

        for (int id : ids) {
            RemoteViews v = new RemoteViews(context.getPackageName(), R.layout.widget_w06_aurora);
            v.setTextViewText(R.id.w06_pill_subject, currentSubject);
            v.setTextViewText(R.id.w06_pill_timer, timerLabel);
            v.setTextViewText(R.id.w06_prelims_days, String.valueOf(daysToPrelims));
            v.setTextViewText(R.id.w06_weekly_hours, formatMinutes(todayMin));
            v.setTextViewText(R.id.w06_weekly_goal, "of " + dailyGoalHours + "h Daily Target");
            v.setProgressBar(R.id.w06_weekly_bar, 100, weeklyPct, false);
            v.setOnClickPendingIntent(R.id.w06_root, createDeepLinkPendingIntent(context, "focus", 60));
            v.setOnClickPendingIntent(R.id.w06_btn_play, createDeepLinkPendingIntent(context, "focus", 61));
            awm.updateAppWidget(id, v);
        }
    }
}
