package com.example.cogopractice;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;

public class MainActivity extends Activity {
    // ② 전역변수: 화면과 A/R/G/B 값을 여러 메서드에서 같이 사용
    View preview;
    int[] channels = {255, 0, 0, 0};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // ③ onCreate: XML을 먼저 읽고, 막대와 표시 숫자를 연결
        preview = findViewById(R.id.colorPreview);
        findViewById(R.id.sll).setOnTouchListener(new ColorTouch(0, R.id.alphatext));
        findViewById(R.id.redline).setOnTouchListener(new ColorTouch(1, R.id.redtext));
        findViewById(R.id.greenline).setOnTouchListener(new ColorTouch(2, R.id.greentext));
        findViewById(R.id.blueline).setOnTouchListener(new ColorTouch(3, R.id.bluetext));
        showColor();
    }

    // ④ 함수: 저장된 A/R/G/B 값을 미리보기에 적용
    void showColor() {
        preview.setBackgroundColor(Color.argb(channels[0], channels[1], channels[2], channels[3]));
    }

    // ⑤ 리스너: onCreate 밖, MainActivity 안
    class ColorTouch implements View.OnTouchListener {
        int index;
        int valueId;

        ColorTouch(int index, int valueId) {
            this.index = index;
            this.valueId = valueId;
        }

        @Override
        public boolean onTouch(View v, MotionEvent event) {
            int action = event.getAction();
            if (action != MotionEvent.ACTION_DOWN
                    && action != MotionEvent.ACTION_MOVE
                    && action != MotionEvent.ACTION_UP) {
                return true;
            }
            if (v.getWidth() <= 0) return true;
            // 막대 안에서 누른 x를 0~255로 변환
            int value = Math.round(event.getX() * 255f / v.getWidth());
            if (value < 0) value = 0;
            if (value > 255) value = 255;
            channels[index] = value;
            TextView valueText = findViewById(valueId);
            valueText.setText(String.valueOf(value)); // setText(int)는 문자열 리소스로 해석
            showColor();
            if (action == MotionEvent.ACTION_UP) v.performClick();
            return true;
        }
    }
}
