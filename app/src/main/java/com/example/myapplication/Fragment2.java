package com.example.myapplication;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.myapplication.databinding.Fragment2Binding;

public class Fragment2 extends Fragment {

    /**
     * Interface for communicating with the Host Activity.
     * The Activity implements this to receive user data from Fragment2.
     */
    public interface OnFragment2InteractionListener {
        void onContinueToFragment3(String name, String email, String gender);
    }

    public Fragment2() {
        // Required empty public constructor
    }

    public static Fragment2 newInstance() {
        return new Fragment2();
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_2, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        final Fragment2Binding binding = Fragment2Binding.bind(view);

        // Safely get the listener from the host Activity
        final OnFragment2InteractionListener listener;
        if (getActivity() instanceof OnFragment2InteractionListener) {
            listener = (OnFragment2InteractionListener) getActivity();
        } else {
            listener = null;
        }

        binding.buttonContinueFragment2.setOnClickListener(v -> {
            String name = (binding.editTextName.getText() != null) ? binding.editTextName.getText().toString().trim() : "";
            String email = (binding.editTextEmail.getText() != null) ? binding.editTextEmail.getText().toString().trim() : "";
            String gender = "";

            // Determine selected gender from RadioGroup
            int selectedId = binding.radioGroupGender.getCheckedRadioButtonId();
            if (selectedId == R.id.radioMale) {
                gender = getString(R.string.gender_male);
            } else if (selectedId == R.id.radioFemale) {
                gender = getString(R.string.gender_female);
            } else if (selectedId == R.id.radioOther) {
                gender = getString(R.string.gender_other);
            }

            // --- Validation ---
            if (TextUtils.isEmpty(name)) {
                binding.editTextName.setError(getString(R.string.error_name_required));
                binding.editTextName.requestFocus();
                return;
            }
            if (TextUtils.isEmpty(email) || !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                binding.editTextEmail.setError(getString(R.string.error_email_invalid));
                binding.editTextEmail.requestFocus();
                return;
            }
            if (TextUtils.isEmpty(gender)) {
                Toast.makeText(getContext(), R.string.error_gender_required, Toast.LENGTH_SHORT).show();
                return;
            }

            // All fields valid — notify the host Activity
            if (listener != null) {
                listener.onContinueToFragment3(name, email, gender);
            }
        });
    }
}