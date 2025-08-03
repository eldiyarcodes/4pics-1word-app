package com.example.a4_photo_1_word;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.example.a4_photo_1_word.databinding.ActivityGameTwoBinding;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GameTwoActivity extends AppCompatActivity {

    private ActivityGameTwoBinding binding;
    private static final String CORRECT_WORD = "СПОРТ";
    private List<Button> letterButtons;
    private Map<String, Button> letterToButtonMap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityGameTwoBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        initializeLetterButtons();
        initImage();
        initListeners();
        initBtnClear();
        initBtnCheck();
    }

    private void initializeLetterButtons() {
        letterButtons = Arrays.asList(
            binding.letter1, binding.letter2, binding.letter3, binding.letter4,
            binding.letter5, binding.letter6, binding.letter7, binding.letter8,
            binding.letter9, binding.letter10, binding.letter11, binding.letter12
        );
        
        letterToButtonMap = new HashMap<>();
        for (Button button : letterButtons) {
            letterToButtonMap.put(button.getText().toString(), button);
        }
    }

    private void initBtnCheck() {
        binding.btnCheck.setOnClickListener(view -> {
            String input = binding.etLetter.getText().toString();
            if (input.equals(CORRECT_WORD)) {
                showSuccessDialog();
            } else if (input.isEmpty()) {
                Toast.makeText(this, "Поле пустое!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Неверно!", Toast.LENGTH_SHORT).show();
                binding.etLetter.setText("");
                letterButtons.forEach(button -> button.setVisibility(View.VISIBLE));
            }
        });
    }

    private void showSuccessDialog() {
        new MaterialAlertDialogBuilder(this)
            .setTitle("Вы угадали слово!")
            .setMessage("Переходим на следующий экран?")
            .setPositiveButton("Дальше!", (dialog, which) -> navigateTo(GameThreeActivity.class))
            .setNegativeButton("В главное меню!", (dialog, which) -> navigateTo(MainActivity.class))
            .show();
    }

    private void navigateTo(Class<?> targetActivity) {
        Intent intent = new Intent(this, targetActivity);
        startActivity(intent);
        finish();
    }

    private void initBtnClear() {
        binding.etLetter.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable s) {
                binding.btnClear.setVisibility(s.length() > 0 ? View.VISIBLE : View.GONE);
            }
        });

        binding.btnClear.setOnClickListener(view -> {
            String text = binding.etLetter.getText().toString();
            if (!text.isEmpty()) {
                String lastLetter = String.valueOf(text.charAt(text.length() - 1));
                binding.etLetter.setText(text.substring(0, text.length() - 1));
                Button button = letterToButtonMap.get(lastLetter);
                if (button != null) {
                    button.setVisibility(View.VISIBLE);
                }
            }
        });
    }

    private void initListeners() {
        View.OnClickListener letterClickListener = view -> {
            Button button = (Button) view;
            binding.etLetter.append(button.getText().toString());
            button.setVisibility(View.INVISIBLE);
        };

        letterButtons.forEach(button -> button.setOnClickListener(letterClickListener));
    }

    private void initImage() {
        Glide.with(this)
            .load("https://img.freepik.com/premium-photo/composition-various-sport-equipment-fitness-games_93675-82046.jpg")
            .into(binding.imageOne);
        Glide.with(this)
            .load("https://i.pinimg.com/236x/d4/62/18/d46218215e7f252b112e3a0372d1bdc5.jpg")
            .into(binding.imageTwo);
        Glide.with(this)
            .load("https://cdn.pixabay.com/photo/2018/06/12/20/17/soccer-3471402_640.jpg")
            .into(binding.imageThree);
        Glide.with(this)
            .load("https://www.visitmorocco.com/sites/default/files/thumbnails/image/maigrir-vite-sans-r%C3%A9gime-sans-sport-niaque-gain-vitesse-reussir-success.jpg")
            .into(binding.imageFour);
    }
}
