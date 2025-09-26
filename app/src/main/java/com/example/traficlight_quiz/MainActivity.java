package com.example.traficlight_quiz;


import androidx.appcompat.app.AppCompatActivity;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {
    Button start ,change;
    RelativeLayout Left_side, Right_side;


    private Handler handler;
    private Runnable runnable;

    private static final int Y = 2000;
    private static final int RG = 4000;

    private static boolean isrunning = true;
    // Explicit sequences per requirement
    private final int[] leftSequence = new int[]{ Color.GREEN, Color.YELLOW, Color.RED, Color.YELLOW, Color.GREEN };
    private final int[] rightSequence = new int[]{ Color.RED, Color.YELLOW, Color.GREEN, Color.YELLOW, Color.RED };
    private int sequenceIndex = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize all views
        Right_side = findViewById(R.id.right_side);
        Left_side = findViewById(R.id.left_side);
        start = findViewById(R.id.start);
        change = findViewById(R.id.change);



        // Set initial colors using sequence index 0
        applySequenceIndex(0);

        manualchange();
        startAutochangeColor();
    }

    public void startAutochangeColor(){
        start.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                start.setEnabled(false); // Disable button while running
                setupAutochangeColor();

            }
        });
    }

    public void manualchange(){

        change.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                start.setEnabled(true);

                try {
                    if (sequenceIndex == leftSequence.length - 2) {
                        sequenceIndex = 0;
                        Thread.sleep(2000);
                        applySequenceIndex(sequenceIndex);
                    }
                    else{
                        sequenceIndex += 1;
                        Thread.sleep(4000);
                        applySequenceIndex(sequenceIndex);

                    }
                }catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }



            }
        });


    }

    public void setupAutochangeColor(){
        isrunning = true;

        handler = new Handler(Looper.getMainLooper());
        runnable = new Runnable() {
            @Override
            public void run() {
                if (isrunning) {
                    if (sequenceIndex == leftSequence.length - 1) {
                        applySequenceIndex(sequenceIndex);
                        stop();
                    } else {
                        sequenceIndex += 1;
                        applySequenceIndex(sequenceIndex);
                    }
                    if (sequenceIndex == 1 || sequenceIndex == 3) {
                        handler.postDelayed(runnable, Y);
                    }else {
                        handler.postDelayed(runnable,RG);
                    }
                }else{
                    return;
                }
            }
        };


        handler.postDelayed(runnable, 1000);
    }

    public void stop(){
        if (handler != null && runnable != null) {
            handler.removeCallbacks(runnable);
            start.setEnabled(true);
            isrunning = false;
            sequenceIndex = 0;


        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        stop(); // Stop the handler when activity is paused
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        stop(); // Stop the handler when activity is destroyed
    }



    private void applySequenceIndex(int index){
        Left_side.setBackgroundColor(leftSequence[index]);
        Right_side.setBackgroundColor(rightSequence[index]);
    }
}