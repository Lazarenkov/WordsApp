package com.example.mywordapp.main;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.preference.Preference;
import androidx.preference.PreferenceFragmentCompat;
import com.example.mywordapp.R;
import com.example.mywordapp.props.Props;

public class SettingsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(android.R.id.content, new SettingsFragment())
                    .commit();
        }
    }

    public static class SettingsFragment extends PreferenceFragmentCompat
            implements SharedPreferences.OnSharedPreferenceChangeListener {

        @Override
        public void onCreatePreferences(Bundle savedInstanceState, String rootKey) {
            setPreferencesFromResource(R.xml.preferences, rootKey);
            SharedPreferences prefs = getPreferenceManager().getSharedPreferences();
            prefs.registerOnSharedPreferenceChangeListener(this);
            updateFields(prefs);

            Preference copyPref = findPreference("pref_copy_clipboard");
            if (copyPref != null) {
                copyPref.setOnPreferenceClickListener(p -> {
                    copyToClipboard();
                    return true;
                });
            }
        }

        @Override
        public void onSharedPreferenceChanged(SharedPreferences prefs, String key) {
            if ("pref_repeat_learned".equals(key) || "pref_set_size".equals(key)) {
                Props.wasChanged();
            }
            updateFields(prefs);
        }

        private void updateFields(SharedPreferences prefs) {
            Props.setRepeatLearned(prefs.getBoolean("pref_repeat_learned", false));
            try {
                Props.setSize(Integer.parseInt(prefs.getString("pref_set_size", "20")));
            } catch (NumberFormatException ignored) {
            }
        }

        private void copyToClipboard() {
            ClipboardManager clipboard = (ClipboardManager) requireContext().getSystemService(Context.CLIPBOARD_SERVICE);
            ClipData clip = ClipData.newPlainText("words", Props.getWords());
            clipboard.setPrimaryClip(clip);
            Toast.makeText(getContext(), "Copied", Toast.LENGTH_SHORT).show();
        }

        @Override
        public void onDestroy() {
            super.onDestroy();
            getPreferenceManager().getSharedPreferences().unregisterOnSharedPreferenceChangeListener(this);
        }
    }
}