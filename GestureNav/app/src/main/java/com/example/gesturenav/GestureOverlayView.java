package com.example.gesturenav;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;

public class GestureOverlayView extends View {

    private static final int RED = 0xFF8B0016;
    private static final long SHOW_MS = 1500;

    private final Paint line = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint fill = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint ring = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final float d;

    private int mode = 0;
    private float sx, sy, ex, ey;
    private float px, py;

    private final Runnable clear = () -> { mode = 0; invalidate(); };

    public GestureOverlayView(Context c, AttributeSet a) {
        super(c, a);
        d = getResources().getDisplayMetrics().density;
        line.setColor(RED);
        line.setStyle(Paint.Style.STROKE);
        line.setStrokeWidth(4 * d);
        fill.setColor(RED);
        fill.setStyle(Paint.Style.FILL);
        ring.setColor(RED);
        ring.setStyle(Paint.Style.STROKE);
        ring.setStrokeWidth(3 * d);
    }

    public void showArrow(float rawSx, float rawSy, float rawEx, float rawEy) {
        int[] loc = new int[2];
        getLocationOnScreen(loc);
        sx = rawSx - loc[0];  sy = rawSy - loc[1];
        ex = rawEx - loc[0];  ey = rawEy - loc[1];
        mode = 1;
        schedule();
    }

    public void showLongPress(float rawX, float rawY) {
        int[] loc = new int[2];
        getLocationOnScreen(loc);
        px = rawX - loc[0];
        py = rawY - loc[1];
        mode = 2;
        schedule();
    }

    private void schedule() {
        removeCallbacks(clear);
        postDelayed(clear, SHOW_MS);
        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        if (mode == 1) {
            canvas.drawLine(sx, sy, ex, ey, line);
            canvas.drawCircle(sx, sy, 10 * d, fill);

            double ang = Math.atan2(ey - sy, ex - sx);
            float len = 22 * d;
            double spread = Math.toRadians(28);
            Path head = new Path();
            head.moveTo(ex, ey);
            head.lineTo((float) (ex - len * Math.cos(ang - spread)),
                    (float) (ey - len * Math.sin(ang - spread)));
            head.lineTo((float) (ex - len * Math.cos(ang + spread)),
                    (float) (ey - len * Math.sin(ang + spread)));
            head.close();
            canvas.drawPath(head, fill);
        } else if (mode == 2) {
            canvas.drawCircle(px, py, 28 * d, ring);
            canvas.drawCircle(px, py, 21 * d, fill);
        }
    }
}