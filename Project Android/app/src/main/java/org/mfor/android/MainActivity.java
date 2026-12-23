package org.mfor.android;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.provider.OpenableColumns;
import android.view.Gravity;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.TextView;

import java.util.HashMap;
import java.util.Map;

public final class MainActivity extends Activity {
    private static final int REQUEST_ROM = 1;
    private static final int BLUE = Color.rgb(24, 55, 119);
    private final int padding = 16;
    private final Map<String, Boolean> checkStates = new HashMap<>();
    private LinearLayout optionPanel;
    private EditText seedInput;
    private EditText seedCountInput;
    private CheckBox createPatchInput;
    private TextView romLabel;
    private String selectedRomName;
    private String seedValue = "";
    private String seedCountValue = "1";
    private int difficultyLevel;
    private boolean createPatchValue;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showScreen(false);
    }

    private void showScreen(boolean cosmetic) {
        if (seedInput != null) {
            seedValue = seedInput.getText().toString();
            seedCountValue = seedCountInput.getText().toString();
            createPatchValue = createPatchInput.isChecked();
        }

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(padding, padding, padding, padding);
        root.setBackgroundColor(Color.rgb(250, 250, 250));

        seedInput = new EditText(this);
        seedInput.setSingleLine(true);
        seedInput.setHint("Seed value (vazio = aleatória)");
        seedInput.setText(seedValue);
        root.addView(seedInput, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, wrapContent()));

        LinearLayout tabs = new LinearLayout(this);
        Button logicTab = new Button(this);
        logicTab.setText("Lógica");
        Button cosmeticTab = new Button(this);
        cosmeticTab.setText("Cosmético");
        tabs.addView(logicTab, new LinearLayout.LayoutParams(0, wrapContent(), 1));
        tabs.addView(cosmeticTab, new LinearLayout.LayoutParams(0, wrapContent(), 1));
        root.addView(tabs);

        ScrollView scroll = new ScrollView(this);
        optionPanel = new LinearLayout(this);
        optionPanel.setOrientation(LinearLayout.VERTICAL);
        optionPanel.setPadding(0, padding / 2, 0, padding / 2);
        scroll.addView(optionPanel);
        root.addView(scroll, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 0, 1));

        logicTab.setOnClickListener(v -> showScreen(false));
        cosmeticTab.setOnClickListener(v -> showScreen(true));
        if (cosmetic) {
            addLabel(optionPanel, "Embaralhamento de paleta");
            addCheckBox(optionPanel, "Tilesets");
            addCheckBox(optionPanel, "Sprites");
            addCheckBox(optionPanel, "Suits");
            addCheckBox(optionPanel, "Beams");
        } else {
            addLabel(optionPanel, "Dificuldade");
            TextView difficultyValue = addLabel(optionPanel, "0");
            SeekBar difficulty = new SeekBar(this);
            difficulty.setMax(5);
            difficulty.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
                @Override
                public void onProgressChanged(SeekBar bar, int value, boolean fromUser) {
                    difficultyLevel = value;
                    difficultyValue.setText(Integer.toString(value));
                }

                @Override
                public void onStartTrackingTouch(SeekBar bar) {}

                @Override
                public void onStopTrackingTouch(SeekBar bar) {}
            });
            difficulty.setProgress(difficultyLevel);
            optionPanel.addView(difficulty);
            addCheckBox(optionPanel, "Gerar seed de corrida");
            addCheckBox(optionPanel, "Ocultar gráficos dos itens");
            addCheckBox(optionPanel, "Separar itens major/minor");
            addCheckBox(optionPanel, "Melhorias de mísseis habilitam mísseis");
            addCheckBox(optionPanel, "Habilitar Power Bombs sem Bombs");
            addCheckBox(optionPanel, "Hazard runs");
            addCheckBox(optionPanel, "Separar níveis de segurança");
            addLabel(optionPanel, "Embaralhamento de setores");
            addCheckBox(optionPanel, "Embaralhar setores");
            addCheckBox(optionPanel, "Embaralhar tubos");
        }

        romLabel = new TextView(this);
        romLabel.setText(selectedRomName == null
                ? "ROM: nenhum arquivo selecionado"
                : "ROM: " + selectedRomName);
        romLabel.setPadding(0, padding / 2, 0, padding / 2);
        root.addView(romLabel);

        Button chooseRom = new Button(this);
        chooseRom.setText("Selecionar ROM original");
        chooseRom.setOnClickListener(v -> selectRom());
        root.addView(chooseRom);

        LinearLayout footer = new LinearLayout(this);
        footer.setGravity(Gravity.CENTER_VERTICAL);
        seedCountInput = new EditText(this);
        seedCountInput.setInputType(android.text.InputType.TYPE_CLASS_NUMBER);
        seedCountInput.setSingleLine(true);
        seedCountInput.setText(seedCountValue);
        seedCountInput.setHint("Seeds");
        footer.addView(seedCountInput, new LinearLayout.LayoutParams(0, wrapContent(), 1));

        createPatchInput = new CheckBox(this);
        createPatchInput.setText("Criar patch");
        createPatchInput.setChecked(createPatchValue);
        footer.addView(createPatchInput, new LinearLayout.LayoutParams(0, wrapContent(), 1));

        Button generate = new Button(this);
        generate.setText("Gerar");
        generate.setTextColor(Color.WHITE);
        generate.setBackgroundTintList(android.content.res.ColorStateList.valueOf(BLUE));
        generate.setOnClickListener(v -> showEngineUnavailable());
        footer.addView(generate);
        root.addView(footer);

        TextView offlineNote = new TextView(this);
        offlineNote.setText("Offline • Android 8+ • motor de geração não incluído");
        offlineNote.setTextColor(Color.DKGRAY);
        offlineNote.setTextSize(12);
        offlineNote.setGravity(Gravity.CENTER);
        root.addView(offlineNote);

        setContentView(root);
    }

    private int wrapContent() {
        return LinearLayout.LayoutParams.WRAP_CONTENT;
    }

    private TextView addLabel(LinearLayout parent, String text) {
        TextView label = new TextView(this);
        label.setText(text);
        label.setTextColor(BLUE);
        label.setTextSize(14);
        label.setPadding(4, 8, 4, 4);
        parent.addView(label);
        return label;
    }

    private void addCheckBox(LinearLayout parent, String text) {
        CheckBox checkBox = new CheckBox(this);
        checkBox.setText(text);
        checkBox.setChecked(checkStates.getOrDefault(text, false));
        checkBox.setOnCheckedChangeListener((button, checked) -> checkStates.put(text, checked));
        parent.addView(checkBox);
    }

    private void selectRom() {
        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
        intent.addCategory(Intent.CATEGORY_OPENABLE);
        intent.setType("*/*");
        startActivityForResult(intent, REQUEST_ROM);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode != REQUEST_ROM || resultCode != RESULT_OK || data == null) {
            return;
        }
        Uri uri = data.getData();
        if (uri == null) {
            return;
        }
        try {
            getContentResolver().takePersistableUriPermission(
                    uri, Intent.FLAG_GRANT_READ_URI_PERMISSION);
        } catch (SecurityException ignored) {
            // Some document providers do not offer persistable URI permissions.
        }
        selectedRomName = queryDisplayName(uri);
        if (romLabel != null) {
            romLabel.setText("ROM: " + selectedRomName);
        }
    }

    private String queryDisplayName(Uri uri) {
        try (Cursor cursor = getContentResolver().query(
                uri, new String[]{OpenableColumns.DISPLAY_NAME}, null, null, null)) {
            if (cursor != null && cursor.moveToFirst()) {
                int column = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME);
                if (column >= 0) {
                    return cursor.getString(column);
                }
            }
        }
        String fallback = uri.getLastPathSegment();
        return fallback == null ? "arquivo selecionado" : fallback;
    }

    private void showEngineUnavailable() {
        new AlertDialog.Builder(this)
                .setTitle("Motor de geração indisponível")
                .setMessage("Este projeto contém a interface Android, mas não o código-fonte "
                        + "do randomizador. O MFOR.exe é um executável Windows e não pode "
                        + "ser executado diretamente no Android; nenhuma seed ou patch foi gerado.")
                .setPositiveButton("OK", null)
                .show();
    }
}
