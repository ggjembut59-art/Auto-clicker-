package com.example.autoclicker;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.GestureDescription;
import android.graphics.Path;
import android.view.accessibility.AccessibilityEvent;

public class AutoClickService extends AccessibilityService {

    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {
        // Logika untuk mendeteksi event jika diperlukan
    }

    @Override
    public void onInterrupt() {
        // Dipanggil saat layanan dihentikan oleh sistem
    }

    // Fungsi untuk melakukan ketukan di koordinat layar tertentu (X, Y)
    public void clickAt(float x, float y) {
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.N) {
            Path path = new Path();
            path.moveTo(x, y);
            
            GestureDescription.StrokeDescription strokeDescription = 
                new GestureDescription.StrokeDescription(path, 0, 50); // Durasi klik 50ms
            
            GestureDescription.Builder gestureBuilder = new GestureDescription.Builder();
            gestureBuilder.addStroke(strokeDescription);
            
            dispatchGesture(gestureBuilder.build(), new GestureResultCallback() {
                @Override
                public void onCompleted(GestureDescription gestureDescription) {
                    super.onCompleted(gestureDescription);
                    // Ketukan berhasil
                }

                @Override
                public void onCancelled(GestureDescription gestureDescription) {
                    super.onCancelled(gestureDescription);
                    // Ketukan dibatalkan
                }
            }, null);
        }
    }
}
