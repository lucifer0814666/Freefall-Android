package com.example.freefall;
import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.AccessibilityButtonController;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.app.AlertDialog;
import android.view.WindowManager;
import java.util.ArrayList;
public class SriScreenService extends AccessibilityService {
 private AlertDialog dialog;
 private final AccessibilityButtonController.AccessibilityButtonCallback callback=new AccessibilityButtonController.AccessibilityButtonCallback(){
 @Override public void onClicked(AccessibilityButtonController c){inspect();}
 };
 @Override protected void onServiceConnected(){super.onServiceConnected();getAccessibilityButtonController().registerAccessibilityButtonCallback(callback);}
 @Override public void onAccessibilityEvent(AccessibilityEvent e){}
 @Override public void onInterrupt(){if(dialog!=null)dialog.dismiss();}
 @Override public void onDestroy(){getAccessibilityButtonController().unregisterAccessibilityButtonCallback(callback);onInterrupt();super.onDestroy();}
 private void inspect(){AccessibilityNodeInfo root=getRootInActiveWindow();if(root==null)return;ArrayList<String> labels=new ArrayList<>();collect(root,labels,0);if(dialog!=null)dialog.dismiss();dialog=new AlertDialog.Builder(this).setTitle("Sri • local screen guide").setMessage(labels.isEmpty()?"No readable controls in this window.":android.text.TextUtils.join("\n",labels)).setPositiveButton("Close",null).create();if(dialog.getWindow()!=null)dialog.getWindow().setType(WindowManager.LayoutParams.TYPE_ACCESSIBILITY_OVERLAY);dialog.show();}
 private void collect(AccessibilityNodeInfo n,ArrayList<String> labels,int depth){if(n==null||depth>20||labels.size()>=40||n.isPassword()||n.isEditable()||!n.isVisibleToUser())return;CharSequence label=n.getContentDescription();if(label==null||label.length()==0)label=n.getText();if(label!=null&&label.length()>0){String s=label.toString();labels.add(s.substring(0,Math.min(120,s.length())));}for(int i=0;i<n.getChildCount()&&labels.size()<40;i++)collect(n.getChild(i),labels,depth+1);}
}
