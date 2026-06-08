package com.example.purifyapp;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import android.view.inputmethod.InputMethodManager;

public class MainActivity extends AppCompatActivity {

    private EditText editTextMoyamoya;
    private TextView textSmoke;
    private Button buttonPurify;

    private MediaPlayer mediaPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextMoyamoya = findViewById(R.id.editTextMoyamoya);
        textSmoke = findViewById(R.id.textSmoke);
        buttonPurify = findViewById(R.id.buttonPurify);

        buttonPurify.setOnClickListener(v -> startPurification());
    }

    @Override
    protected void onResume() {
        super.onResume();

        editTextMoyamoya.setVisibility(View.VISIBLE);
        buttonPurify.setVisibility(View.VISIBLE);

        textSmoke.setVisibility(View.GONE);

        textSmoke.setAlpha(1f);
        textSmoke.setTranslationY(0f);
        textSmoke.setScaleX(1f);
        textSmoke.setScaleY(1f);

        editTextMoyamoya.setText("");
    }

    private void startPurification() {
        hideKeyboard();

        String moyamoya =
                editTextMoyamoya.getText().toString().trim();

        if (moyamoya.isEmpty()) {
            moyamoya = "モヤモヤ";
        }

        // 入力文字を煙用TextViewへコピー
        textSmoke.setText(moyamoya);

        textSmoke.setVisibility(View.VISIBLE);

        // 入力欄とボタンを隠す
        editTextMoyamoya.setVisibility(View.INVISIBLE);
        buttonPurify.setVisibility(View.INVISIBLE);

        startSmokeAnimation();

        mediaPlayer = MediaPlayer.create(
                MainActivity.this,
                R.raw.shinto_purification_kagurasuzu);

        mediaPlayer.setOnCompletionListener(mp -> {

            mp.release();

            Intent intent =
                    new Intent(
                            MainActivity.this,
                            ResultActivity.class);

            startActivity(intent);
        });

        mediaPlayer.start();
    }

    private void startSmokeAnimation() {

        ObjectAnimator moveY =
                ObjectAnimator.ofFloat(
                        textSmoke,
                        "translationY",
                        0f,
                        -400f);

        ObjectAnimator fade =
                ObjectAnimator.ofFloat(
                        textSmoke,
                        "alpha",
                        1f,
                        0f);

        ObjectAnimator scaleX =
                ObjectAnimator.ofFloat(
                        textSmoke,
                        "scaleX",
                        1f,
                        3f);

        ObjectAnimator scaleY =
                ObjectAnimator.ofFloat(
                        textSmoke,
                        "scaleY",
                        1f,
                        3f);

        AnimatorSet animatorSet = new AnimatorSet();

        animatorSet.playTogether(
                moveY,
                fade,
                scaleX,
                scaleY);

        animatorSet.setDuration(7000);

        animatorSet.start();
    }

    private void hideKeyboard() {

        InputMethodManager imm =
                (InputMethodManager) getSystemService(INPUT_METHOD_SERVICE);

        if (imm != null && getCurrentFocus() != null) {
            imm.hideSoftInputFromWindow(
                    getCurrentFocus().getWindowToken(),
                    0);
        }
    }

    @Override
    protected void onDestroy() {

        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }

        super.onDestroy();
    }
}