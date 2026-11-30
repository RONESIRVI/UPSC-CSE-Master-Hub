package com.upscconquest.app;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.widget.RemoteViews;
import java.util.Locale;

/** DESIGN 04 — Bento Studio (4×4): 7-day bars + Syllabus % + Rev Queue + Shortcut Dock */
public class W04BentoWidgetProvider extends CSEPrepWidgetBase {
    @Override
    public void onUpdate(Context context, AppWidgetManager awm, int[] ids) {
        SharedPreferences p = getPrefs(context);
        int syllabusPercent = p.getInt("syllabusPercent", 0);
        int syllabusMastered = p.getInt("syllabusMastered", 0);
        int syllabusTotal = p.getInt("syllabusTotal", 0);
        int revDue = p.getInt("revisionDueCount", 0);
        String userName = p.getString("userName", "Aspirant");
        int streak = p.getInt("studyStreak", 0);

        for (int id : ids) {
            RemoteViews v = new RemoteViews(context.getPackageName(), R.layout.widget_w04_bento);
            v.setTextViewText(R.id.w04_username, userName + " • Day " + streak + "/365");
            v.setTextViewText(R.id.w04_syllabus_pct, String.format(Locale.US, "%.1f%%", (float) syllabusPercent));
            v.setTextViewText(R.id.w04_syllabus_sub, syllabusMastered + " / " + syllabusTotal + " Topics");
            v.setTextViewText(R.id.w04_rev_count, revDue + " Due");
            v.setOnClickPendingIntent(R.id.w04_root, createDeepLinkPendingIntent(context, "home", 40));
            v.setOnClickPendingIntent(R.id.w04_btn_toppers, createDeepLinkPendingIntent(context, "pdfs", 41));
            v.setOnClickPendingIntent(R.id.w04_btn_pdfs, createDeepLinkPendingIntent(context, "pdfs", 42));
            v.setOnClickPendingIntent(R.id.w04_btn_pyqs, createDeepLinkPendingIntent(context, "pyqs", 43));
            v.setOnClickPendingIntent(R.id.w04_btn_ocr, createDeepLinkPendingIntent(context, "ocr", 44));
            awm.updateAppWidget(id, v);
        }
    }
}
