package com.example.freefall;
import java.util.Locale;
public final class Commands {
 public static String normalize(String input) { String s=input.trim(); return s.toLowerCase(Locale.ROOT).startsWith("hey freefall ") ? s.substring(13).trim() : s; }
 public static String type(String input) { String s=normalize(input).toLowerCase(Locale.ROOT); if(s.equals("stop")) return "stop"; if(s.equals("time")) return "time"; if(s.equals("open settings")) return "settings"; if(s.startsWith("search ") && s.length()>7) return "search"; return "unknown"; }
}