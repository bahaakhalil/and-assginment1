package com.example.myapplication;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.myapplication.databinding.Fragment3Binding;

public class Fragment3 extends Fragment {

    private Fragment3Binding binding;

    private static final String ARG_NAME   = "user_name";
    private static final String ARG_EMAIL  = "user_email";
    private static final String ARG_GENDER = "user_gender";

    /**
     * Interface for communicating checkbox state back to the Host Activity.
     * The Activity uses this to call updateButtonState() on Fragment3.
     */
    public interface OnFragment3InteractionListener {
        void onCheckboxStateChanged(boolean isChecked);
    }

    public Fragment3() {
        // Required empty public constructor
    }

    public static Fragment3 newInstance(String name, String email, String gender) {
        Fragment3 fragment = new Fragment3();
        Bundle args = new Bundle();
        args.putString(ARG_NAME,   name);
        args.putString(ARG_EMAIL,  email);
        args.putString(ARG_GENDER, gender);
        fragment.setArguments(args);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = Fragment3Binding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Pull the data passed via Bundle (set by the Host Activity)
        String userName   = getArguments() != null ? getArguments().getString(ARG_NAME,   "") : "";
        String userEmail  = getArguments() != null ? getArguments().getString(ARG_EMAIL,  "") : "";
        String userGender = getArguments() != null ? getArguments().getString(ARG_GENDER, "") : "";

        // Display the user's info
        binding.textViewDisplayName.setText(userName);
        binding.textViewDisplayEmail.setText(userEmail);
        binding.textViewDisplayGender.setText(userGender);

        // Button starts disabled; the checkbox controls it via the Activity interface
        binding.buttonFinish.setEnabled(false);

        // Safely get the listener from the Host Activity
        final OnFragment3InteractionListener listener;
        if (getActivity() instanceof OnFragment3InteractionListener) {
            listener = (OnFragment3InteractionListener) getActivity();
        } else {
            listener = null;
        }

        binding.checkBoxConfirm.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (listener != null) {
                listener.onCheckboxStateChanged(isChecked);
            }
        });
    }

    /**
     * Called by the Host Activity (via the interface) to enable/disable
     * the finish button and update its text accordingly.
     */
    public void updateButtonState(boolean isChecked) {
        if (binding != null) {
            binding.buttonFinish.setEnabled(isChecked);
            binding.buttonFinish.setText(
                    isChecked ? R.string.button_finish : R.string.button_continue
            );
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}