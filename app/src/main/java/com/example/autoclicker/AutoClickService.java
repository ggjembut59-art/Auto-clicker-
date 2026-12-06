package com.example.autoclicker;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.GestureDescription;
import android.graphics.Path;
import android.view.accessibility.AccessibilityEvent;

public class AutoClickService extends AccessibilityService {

    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {
        // Logika event
    }

    @Override
    public void onInterrupt() {
        // Layanan dihentikan
    }

    public void clickAt(float x, float y) {
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.N) {
            Path path = new Path();
            path.moveTo(x, y);
            
            GestureDescription.StrokeDescription strokeDescription = 
                new GestureDescription.StrokeDescription(path, 0, 50);
            
            GestureDescription.Builder gestureBuilder = new GestureDescription.Builder();
            gestureBuilder.addStroke(strokeDescription);
            
            dispatchGesture(gestureBuilder.build(), null, null);
        }
    }
}
