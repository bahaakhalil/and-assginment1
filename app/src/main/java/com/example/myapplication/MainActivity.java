package com.example.myapplication;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import android.os.Bundle;
import android.view.View;

import com.example.myapplication.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity implements
        Fragment2.OnFragment2InteractionListener,
        Fragment3.OnFragment3InteractionListener {

    private ActivityMainBinding binding;
    private int currentFragment = 1;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        if (savedInstanceState == null) {
            Fragment1 fragment1 = Fragment1.newInstance(null, null);
            getSupportFragmentManager()
                    .beginTransaction()
                    .add(R.id.fragment_container, fragment1, "FRAGMENT_1")
                    .commit();
        } else {
            currentFragment = savedInstanceState.getInt("currentFragment", 1);
        }

        getSupportFragmentManager().addOnBackStackChangedListener(this::updateUIBasedOnFragment);
        updateUIBasedOnFragment();

        binding.buttonContinue.setOnClickListener(view -> {
            if (currentFragment == 1) {
                switchToFragment2();
            }
        });
    }

    private void updateUIBasedOnFragment() {
        Fragment current = getSupportFragmentManager().findFragmentById(R.id.fragment_container);
        if (current instanceof Fragment1) {
            currentFragment = 1;
            binding.buttonContinue.setVisibility(View.VISIBLE);
        } else if (current instanceof Fragment2) {
            currentFragment = 2;
            binding.buttonContinue.setVisibility(View.GONE);
        } else if (current instanceof Fragment3) {
            currentFragment = 3;
            binding.buttonContinue.setVisibility(View.GONE);
        }
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt("currentFragment", currentFragment);
    }

    private void switchToFragment2() {
        Fragment2 fragment2 = Fragment2.newInstance();
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment2, "FRAGMENT_2")
                .addToBackStack(null)
                .commit();
    }

    /**
     * Called by Fragment2 via its interface.
     * The Activity receives all user data and passes it to Fragment3.
     */
    @Override
    public void onContinueToFragment3(String name, String email, String gender) {
        Fragment3 fragment3 = Fragment3.newInstance(name, email, gender);
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment3, "FRAGMENT_3")
                .addToBackStack(null)
                .commit();
    }

    /**
     * Called by Fragment3 via its interface when the checkbox state changes.
     * The Activity forwards this back to Fragment3 to update the button.
     * This round-trip enforces the interface-based architecture required by the assignment.
     */
    @Override
    public void onCheckboxStateChanged(boolean isChecked) {
        Fragment fragment = getSupportFragmentManager().findFragmentByTag("FRAGMENT_3");
        if (fragment instanceof Fragment3) {
            ((Fragment3) fragment).updateButtonState(isChecked);
        }
    }

    @Override
    public void onBackPressed() {
        if (getSupportFragmentManager().getBackStackEntryCount() > 0) {
            getSupportFragmentManager().popBackStack();
        } else {
            super.onBackPressed();
        }
    }
}