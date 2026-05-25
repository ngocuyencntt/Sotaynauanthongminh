package com.tan.cookbook.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.*;
import android.widget.*;
import androidx.annotation.*;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tan.cookbook.R;
import com.tan.cookbook.activities.AuthActivity;
import com.tan.cookbook.adapters.SearchHistoryAdapter;
import com.tan.cookbook.database.AppDatabase;
import com.tan.cookbook.databinding.FragmentProfileBinding;
import com.tan.cookbook.models.SearchHistory;
import com.tan.cookbook.utils.SessionManager;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ProfileFragment extends Fragment {

    private FragmentProfileBinding binding;
    private SessionManager session;
    private AppDatabase db;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private SearchHistoryAdapter historyAdapter;
    private List<SearchHistory> historyList = new ArrayList<>();

    private static final int[] AVATAR_RES = {
            R.drawable.avatar_1,
            R.drawable.avatar_2,
            R.drawable.avatar_3
    };

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentProfileBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        session = SessionManager.getInstance(requireContext());
        db      = AppDatabase.getInstance(requireContext());
        setupHistoryRecycler();
        setupActions();
        loadUserData();
    }

    private void loadUserData() {
        if (binding == null) return;
        boolean loggedIn = session.isLoggedIn();

        binding.layoutLoggedIn.setVisibility(loggedIn ? View.VISIBLE : View.GONE);
        binding.layoutGuest.setVisibility(loggedIn ? View.GONE : View.VISIBLE);

        if (loggedIn) {
            String email = session.getUserEmail();
            binding.tvEmail.setText((email != null && !email.isEmpty()) ? email : "user@email.com");
            binding.tvUsername.setText("Người dùng Tan Cookbook");

            int idx = session.getAvatarIndex();
            if (idx >= 0 && idx < AVATAR_RES.length)
                binding.imgAvatar.setImageResource(AVATAR_RES[idx]);

            loadHistory();
        }

        binding.switchDarkMode.setOnCheckedChangeListener(null);
        binding.switchDarkMode.setChecked(session.isDarkMode());
        binding.switchDarkMode.setOnCheckedChangeListener((btn, isChecked) -> {
            session.setDarkMode(isChecked);
            AppCompatDelegate.setDefaultNightMode(
                    isChecked ? AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_NO);
        });

        binding.switchNotifications.setOnCheckedChangeListener(null);
        binding.switchNotifications.setChecked(session.isNotificationsOn());
        binding.switchNotifications.setOnCheckedChangeListener((btn, isChecked) ->
                session.setNotifications(isChecked));
    }

    private void setupHistoryRecycler() {
        historyAdapter = new SearchHistoryAdapter(historyList);
        historyAdapter.setListener(new SearchHistoryAdapter.OnItemClickListener() {
            @Override public void onItemClick(String query) {}
            @Override public void onDeleteClick(SearchHistory item) {
                executor.execute(() -> {
                    db.searchHistoryDao().deleteById(item.getId());
                    loadHistory();
                });
            }
        });
        binding.rvSearchHistory.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.rvSearchHistory.setAdapter(historyAdapter);
    }

    private void loadHistory() {
        int uid = session.getUserId();
        if (uid == -1) return;
        executor.execute(() -> {
            List<SearchHistory> list = db.searchHistoryDao().getRecent(uid);
            if (isAdded() && getActivity() != null) {
                getActivity().runOnUiThread(() -> {
                    if (binding == null) return;
                    historyList.clear();
                    historyList.addAll(list);
                    historyAdapter.updateList(historyList);
                    binding.layoutHistory.setVisibility(list.isEmpty() ? View.GONE : View.VISIBLE);
                });
            }
        });
    }

    private void setupActions() {
        binding.imgAvatar.setOnClickListener(v -> showAvatarPicker());

        if (binding.btnLogin != null) {
            binding.btnLogin.setOnClickListener(v ->
                    startActivity(new Intent(requireContext(), AuthActivity.class)));
        }

        binding.btnLogout.setOnClickListener(v ->
                new AlertDialog.Builder(requireContext())
                        .setTitle("Đăng xuất")
                        .setMessage("Bạn có chắc muốn đăng xuất?")
                        .setPositiveButton("Đăng xuất", (d, w) -> {
                            session.logout();
                            loadUserData();
                            Toast.makeText(requireContext(), "Đã đăng xuất", Toast.LENGTH_SHORT).show();

                            requireActivity().findViewById(R.id.bottom_nav)
                                    .post(() -> ((com.google.android.material.bottomnavigation.BottomNavigationView)
                                            requireActivity().findViewById(R.id.bottom_nav))
                                            .setSelectedItemId(R.id.nav_home));
                        })
                        .setNegativeButton("Hủy", null).show());

        binding.btnDeleteAccount.setOnClickListener(v ->
                new AlertDialog.Builder(requireContext())
                        .setTitle("⚠️ Xóa tài khoản")
                        .setMessage("Toàn bộ dữ liệu sẽ bị xóa vĩnh viễn!")
                        .setPositiveButton("Xóa", (d, w) -> {
                            doDeleteAccount();

                            requireActivity().findViewById(R.id.bottom_nav)
                                    .post(() -> ((com.google.android.material.bottomnavigation.BottomNavigationView)
                                            requireActivity().findViewById(R.id.bottom_nav))
                                            .setSelectedItemId(R.id.nav_home));
                        })
                        .setNegativeButton("Hủy", null)
                        .show());
        if (binding.btnClearHistory != null) {
            binding.btnClearHistory.setOnClickListener(v -> {
                int uid = session.getUserId();
                if (uid == -1) return;
                executor.execute(() -> {
                    db.searchHistoryDao().clearAll(uid);
                    if (isAdded() && getActivity() != null)
                        getActivity().runOnUiThread(() -> {
                            if (binding == null) return;
                            historyList.clear();
                            historyAdapter.updateList(historyList);
                            binding.layoutHistory.setVisibility(View.GONE);
                        });
                });
            });
        }
    }

    private void showAvatarPicker() {
        View dv = LayoutInflater.from(requireContext())
                .inflate(R.layout.dialog_avatar_picker, null);
        ImageView[] avs = {
                dv.findViewById(R.id.img_avatar_1),
                dv.findViewById(R.id.img_avatar_2),
                dv.findViewById(R.id.img_avatar_3)
        };
        AlertDialog dialog = new AlertDialog.Builder(requireContext())
                .setTitle("Chọn ảnh đại diện")
                .setView(dv)
                .setNegativeButton("Hủy", null)
                .create();
        for (int i = 0; i < avs.length; i++) {
            final int idx = i;
            avs[i].setImageResource(AVATAR_RES[idx]);
            avs[i].setOnClickListener(v -> {
                session.setAvatarIndex(idx);
                if (binding != null) binding.imgAvatar.setImageResource(AVATAR_RES[idx]);
                dialog.dismiss();
                Toast.makeText(requireContext(), "Đã cập nhật ảnh đại diện", Toast.LENGTH_SHORT).show();
            });
        }
        dialog.show();
    }

    private void doDeleteAccount() {
        int uid = session.getUserId();
        executor.execute(() -> {
            db.savedRecipeDao().deleteAllForUser(uid);
            db.cookingNoteDao().deleteAllForUser(uid);
            db.searchHistoryDao().clearAll(uid);
            db.userDao().deleteById(uid);
            session.logout();
            if (isAdded() && getActivity() != null)
                getActivity().runOnUiThread(() -> {
                    loadUserData();
                    Toast.makeText(requireContext(), "Tài khoản đã bị xóa", Toast.LENGTH_SHORT).show();
                });
        });
    }

    @Override public void onResume() {
        super.onResume();
        loadUserData();
    }

    @Override public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

    @Override public void onDestroy() {
        if (!executor.isShutdown()) executor.shutdown();
        super.onDestroy();
    }
}