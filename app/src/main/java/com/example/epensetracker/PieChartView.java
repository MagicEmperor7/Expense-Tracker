package com.example.epensetracker;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import java.util.Map;

public class PieChartView extends View {

    private Map<String, Double> data;
    private Paint paint;
    private RectF rectF;

    private int[] colors = {
        Color.parseColor("#FF6384"),
        Color.parseColor("#36A2EB"),
        Color.parseColor("#FFCE56"),
        Color.parseColor("#4BC0C0"),
        Color.parseColor("#9966FF"),
        Color.parseColor("#FF9F40"),
        Color.parseColor("#C9CBCF")
    };

    public PieChartView(Context context, AttributeSet attrs) {
        super(context, attrs);
        paint = new Paint();
        paint.setAntiAlias(true);
        paint.setTextSize(48f);
        paint.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
        rectF = new RectF();
    }

    public void setData(Map<String, Double> data) {
        this.data = data;
        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        if (data == null || data.isEmpty()) return;

        int width = getWidth();
        int height = getHeight();
        

        int chartSize = (int) (width * 0.6f);
        int cx = width / 2;
        int cy = chartSize / 2 + 100;

        rectF.set(cx - chartSize / 2f, cy - chartSize / 2f, cx + chartSize / 2f, cy + chartSize / 2f);

        float total = 0;
        for (Double value : data.values()) {
            total += value.floatValue();
        }

        float startAngle = -90;
        int colorIndex = 0;


        for (Map.Entry<String, Double> entry : data.entrySet()) {
            float sweepAngle = (float) (entry.getValue() / total * 360);
            
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(colors[colorIndex % colors.length]);
            canvas.drawArc(rectF, startAngle, sweepAngle, true, paint);
            

            paint.setStyle(Paint.Style.STROKE);
            paint.setColor(Color.WHITE);
            paint.setStrokeWidth(6f);
            canvas.drawArc(rectF, startAngle, sweepAngle, true, paint);

            startAngle += sweepAngle;
            colorIndex++;
        }


        paint.setStyle(Paint.Style.FILL);
        paint.setColor(Color.parseColor("#F0F2F5")); 
        canvas.drawCircle(cx, cy, chartSize / 2.5f, paint);


        drawLegend(canvas, width, cy + chartSize / 2 + 100, total);
    }

    private void drawLegend(Canvas canvas, int width, float startY, float total) {
        int colorIndex = 0;
        float x = 80;
        float y = startY;
        
        paint.setStyle(Paint.Style.FILL);
        paint.setTextAlign(Paint.Align.LEFT);

        for (Map.Entry<String, Double> entry : data.entrySet()) {

            paint.setColor(colors[colorIndex % colors.length]);
            canvas.drawRoundRect(x, y, x + 50, y + 50, 12, 12, paint);


            paint.setColor(Color.parseColor("#333333"));
            String percent = String.format("%.1f%%", entry.getValue() / total * 100);
            String text = entry.getKey() + "  —  " + percent;
            
            canvas.drawText(text, x + 80, y + 40, paint);

            y += 90;
            colorIndex++;
        }
    }
}
