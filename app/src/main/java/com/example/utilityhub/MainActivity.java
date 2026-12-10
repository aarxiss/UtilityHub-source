
package com.example.utilityhub;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.example.utilityhub.databinding.ActivityMainBinding;
import com.example.utilityhub.fragments.GridPageFragment;

public final class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        binding.viewPager.setAdapter(new FragmentStateAdapter(this) {
            @NonNull @Override public GridPageFragment createFragment(int position) {
                return GridPageFragment.newInstance(position);
            }
            @Override public int getItemCount() { return 2; }
        });
        binding.viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override public void onPageSelected(int position) {
                binding.textPageIndicator.setText(position == 0
                        ? R.string.page_first : R.string.page_second);
            }
        });
    }
}
