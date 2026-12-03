package com.example.gesturenav;

import android.os.Bundle;
import android.view.GestureDetector;
import android.view.MotionEvent;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

public class MainActivity extends AppCompatActivity
        implements GestureDetector.OnGestureListener {

    private static final int MIN_DISTANCE = 50;
    private static final int MIN_VELOCITY = 0;

    private GestureDetector detector;
    private GestureOverlayView overlay;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        overlay = findViewById(R.id.overlay);
        detector = new GestureDetector(this, this);

        if (savedInstanceState == null) {
            show(new OriginalFragment());
        }
    }

    private void show(Fragment f) {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragment_container, f)
                .commit();
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent ev) {
        detector.onTouchEvent(ev);
        return super.dispatchTouchEvent(ev);
    }

    @Override
    public boolean onFling(MotionEvent e1, @NonNull MotionEvent e2,
                           float velocityX, float velocityY) {
        if (e1 == null) return false;
        float dx = e2.getX() - e1.getX();
        float dy = e2.getY() - e1.getY();
        float sx = e1.getRawX(), sy = e1.getRawY();

        if (Math.abs(dx) > Math.abs(dy)) {
            if (Math.abs(dx) > MIN_DISTANCE && Math.abs(velocityX) > MIN_VELOCITY) {
                overlay.showArrow(sx, sy, e2.getRawX(), sy);   // horizontal arrow
                show(dx > 0 ? new RightFragment() : new LeftFragment());
                return true;
            }
        } else {
            if (Math.abs(dy) > MIN_DISTANCE && Math.abs(velocityY) > MIN_VELOCITY) {
                overlay.showArrow(sx, sy, sx, e2.getRawY());   // vertical arrow
                show(dy > 0 ? new DownFragment() : new UpFragment());
                return true;
            }
        }
        return false;
    }

    @Override
    public void onLongPress(@NonNull MotionEvent e) {
        overlay.showLongPress(e.getRawX(), e.getRawY());
        show(new OriginalFragment());
    }

    @Override public boolean onDown(@NonNull MotionEvent e) { return true; }
    @Override public void onShowPress(@NonNull MotionEvent e) { }
    @Override public boolean onSingleTapUp(@NonNull MotionEvent e) { return false; }
    @Override public boolean onScroll(MotionEvent e1, @NonNull MotionEvent e2,
                                      float dx, float dy) { return false; }
}