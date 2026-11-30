package com.upscconquest.app;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.RemoteViews;

public class CSEPrepCommandWidgetProvider extends CSEPrepWidgetBase {

    @Override
    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] appWidgetIds) {
        SharedPreferences prefs = getPrefs(context);

        int todayMinutes = prefs.getInt("todayMinutes", 0);
        int dailyGoalHours = prefs.getInt("dailyGoalHours", 8);
        int studyStreak = prefs.getInt("studyStreak", 0);
        int daysToPrelims = prefs.getInt("daysToPrelims", 0);
        int healthPercent = prefs.getInt("healthPercent", 0);
        int syllabusPercent = prefs.getInt("syllabusPercent", 0);
        int revisionDueCount = prefs.getInt("revisionDueCount", 0);
        int tasksCompleted = prefs.getInt("tasksCompleted", 0);
        int tasksTotal = prefs.getInt("tasksTotal", 0);
        boolean timerRunning = prefs.getBoolean("timerRunning", false);
        int timerSeconds = prefs.getInt("timerSeconds", 0);
        String currentSubject = prefs.getString("currentSubject", "General Studies");
        String nextRevision = prefs.getString("nextRevisionTopic", "All caught up");

        int goalMinutes = Math.max(1, dailyGoalHours * 60);
        int studyProgress = Math.min(100, Math.round((todayMinutes * 100f) / goalMinutes));

        for (int appWidgetId : appWidgetIds) {
            RemoteViews views = new RemoteViews(context.getPackageName(), R.layout.widget_vip_command);

            views.setTextViewText(R.id.widget_cmd_prelims, daysToPrelims + "d to Prelims");
            views.setTextViewText(R.id.widget_cmd_health, healthPercent + "% Health");
            views.setTextViewText(R.id.widget_cmd_hours, formatMinutes(todayMinutes) + " / " + dailyGoalHours + "h");
            views.setProgressBar(R.id.widget_cmd_progress, 100, studyProgress, false);

            views.setTextViewText(R.id.widget_cmd_streak, studyStreak + "d");
            views.setTextViewText(R.id.widget_cmd_syllabus, syllabusPercent + "%");
            views.setTextViewText(R.id.widget_cmd_revision, String.valueOf(revisionDueCount));
            views.setTextViewText(R.id.widget_cmd_tasks, tasksCompleted + "/" + tasksTotal);

            String focusText = timerRunning
                ? "LIVE " + formatTimer(timerSeconds) + " • " + currentSubject
                : (revisionDueCount > 0 ? "Due: " + nextRevision : "Focus: " + currentSubject);
            views.setTextViewText(R.id.widget_cmd_focus_line, focusText);

            Bundle options = appWidgetManager.getAppWidgetOptions(appWidgetId);
            int minHeight = options.getInt(AppWidgetManager.OPTION_APPWIDGET_MIN_HEIGHT, 140);
            views.setViewVisibility(R.id.widget_cmd_actions_row, minHeight >= 115 ? View.VISIBLE : View.GONE);

            views.setOnClickPendingIntent(R.id.widget_cmd_root, createDeepLinkPendingIntent(context, "home", 100));
            views.setOnClickPendingIntent(R.id.widget_cmd_btn_focus, createDeepLinkPendingIntent(context, "focus", 101));
            views.setOnClickPendingIntent(R.id.widget_cmd_btn_pdfs, createDeepLinkPendingIntent(context, "pdfs", 102));
            views.setOnClickPendingIntent(R.id.widget_cmd_btn_revise, createDeepLinkPendingIntent(context, "revision", 103));
            views.setOnClickPendingIntent(R.id.widget_cmd_btn_ocr, createDeepLinkPendingIntent(context, "ocr", 104));

            appWidgetManager.updateAppWidget(appWidgetId, views);
        }
    }
}
