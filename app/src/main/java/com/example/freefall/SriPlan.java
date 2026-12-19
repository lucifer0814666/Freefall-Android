package com.example.freefall;
import java.util.Locale;
import java.util.regex.*;
public final class SriPlan {
 public static int parse(String s,int count){if(s==null)return -1;Matcher m=Pattern.compile("click #[1-9][0-9]{0,2}").matcher(s.trim());if(!m.matches())return -1;int i=Integer.parseInt(s.trim().substring(7))-1;return i<count?i:-1;}
 public static boolean allowed(String s){if(s==null||s.trim().isEmpty())return false;String x=s.toLowerCase(Locale.ROOT);return !Pattern.compile("send|delete|remove|pay|purchase|buy|order|transfer|password|credential|permission|allow|install|uninstall|confirm|submit|reset|security|sign in|log in").matcher(x).find();}
}
