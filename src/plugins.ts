import { registerPlugin } from '@capacitor/core';

export interface ScreenPinningPlugin {
  startPinning(): Promise<void>;
  stopPinning(): Promise<void>;
}

export interface WidgetDataPayload {
  userName: string;
  targetExam: string;
  todayMinutes: number;
  dailyGoalHours: number;
  studyStreak: number;
  daysToPrelims: number;
  healthPercent: number;
  syllabusPercent: number;
  syllabusMastered: number;
  syllabusTotal: number;
  revisionDueCount: number;
  nextRevisionTopic: string;
  tasksCompleted: number;
  tasksTotal: number;
  nextTaskTitle: string;
  timerRunning: boolean;
  timerSeconds: number;
  currentSubject: string;
  weakAreaSubject: string;
  topperQuote: string;
}

export interface WidgetDataPlugin {
  updateWidgetData(data: WidgetDataPayload): Promise<{ synced: boolean }>;
  getPendingDeepLink(): Promise<{ target: string }>;
}

export const ScreenPinning = registerPlugin<ScreenPinningPlugin>('ScreenPinning');
export const WidgetData = registerPlugin<WidgetDataPlugin>('WidgetData');
