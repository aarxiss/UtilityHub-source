package com.example.utilityhub.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import com.example.utilityhub.R;
import com.example.utilityhub.activities.CurrencyActivity;
import com.example.utilityhub.adapters.TileAdapter;
import com.example.utilityhub.databinding.FragmentGridPageBinding;
import com.example.utilityhub.models.TileItem;
import java.util.ArrayList;
import java.util.List;

public final class GridPageFragment extends Fragment {
    private static final String ARG_PAGE_INDEX = "page_index";
    private FragmentGridPageBinding binding;

    public static GridPageFragment newInstance(int pageIndex) {
        GridPageFragment fragment = new GridPageFragment();
        Bundle args = new Bundle();
        args.putInt(ARG_PAGE_INDEX, pageIndex);
        fragment.setArguments(args);
        return fragment;
    }

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentGridPageBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        int pageIndex = getArguments() == null ? 0 : getArguments().getInt(ARG_PAGE_INDEX, 0);
        List<TileItem> items = generateTilesForPage(pageIndex);
        binding.recyclerViewGrid.setLayoutManager(new GridLayoutManager(requireContext(), 3));
        binding.recyclerViewGrid.setAdapter(new TileAdapter(requireContext(), items));
    }

    private List<TileItem> generateTilesForPage(int pageIndex) {
        List<TileItem> items = new ArrayList<>(9);
        int firstNumber = pageIndex * 9 + 1;
        for (int i = 0; i < 9; i++) {
            int tileNumber = firstNumber + i;
            if (tileNumber == 1) {
                items.add(new TileItem("Конвертер валют", android.R.drawable.ic_menu_compass,
                        CurrencyActivity.class));
            } else {
                items.add(new TileItem("Модуль №" + tileNumber,
                        android.R.drawable.ic_menu_help, null));
            }
        }
        return items;
    }

    @Override public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
