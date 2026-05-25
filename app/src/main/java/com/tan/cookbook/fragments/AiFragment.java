package com.tan.cookbook.fragments;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tan.cookbook.adapters.AiMessageAdapter;
import com.tan.cookbook.ai.AiEngine;
import com.tan.cookbook.databinding.FragmentAiBinding;
import com.tan.cookbook.models.AiMessage;
import java.util.ArrayList;
import java.util.List;

public class AiFragment extends Fragment {

    private FragmentAiBinding binding;
    private AiMessageAdapter adapter;
    private static final List<AiMessage> messageList = new ArrayList<>();
    private static final List<List<AiMessage>> chatHistory = new ArrayList<>();
    private final Handler handler = new Handler(Looper.getMainLooper());
    private static final String WELCOME =
            "Chao ban! Minh la Dau bep AI cua Tan Cookbook.\n\n" +
                    "Hoi minh ve:\n- Hom nay an gi?\n- Co nguyen lieu gi, nau gi?\n" +
                    "- Thay the nguyen lieu di ung\n- Cong thuc chi tiet\n- An gi khi vui/buon?";

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentAiBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        if (messageList.isEmpty()) {
            messageList.add(new AiMessage(
                    "Chào bạn! 👨‍🍳 Mình là Đầu bếp AI của Tan Cookbook.\n\n" +
                            "Hỏi mình về:\n• 🍽️ Hôm nay ăn gì?\n• 🥬 Có nguyên liệu gì, nấu gì?\n" +
                            "• ⚠️ Thay thế nguyên liệu dị ứng\n• 📖 Công thức chi tiết\n• 😊 Ăn gì khi vui/buồn?",
                    AiMessage.TYPE_AI));
        }
        adapter = new AiMessageAdapter(requireContext(), messageList);
        LinearLayoutManager lm = new LinearLayoutManager(requireContext());
        lm.setStackFromEnd(true);
        binding.rcvChat.setLayoutManager(lm);
        binding.rcvChat.setAdapter(adapter);
        if (!messageList.isEmpty())
            binding.rcvChat.scrollToPosition(messageList.size() - 1);

        binding.btnSend.setOnClickListener(v -> sendMessage());

        binding.btnNewChat.setOnClickListener(v -> {
            if (messageList.size() > 1) chatHistory.add(new ArrayList<>(messageList));
            messageList.clear();
            messageList.add(new AiMessage(
                    "Chat mới! Bạn muốn hỏi gì? 😊", AiMessage.TYPE_AI));
            adapter.notifyDataSetChanged();
        });

        binding.btnHistory.setOnClickListener(v -> showHistoryDialog());

        binding.btnClearChat.setOnClickListener(v ->
                new AlertDialog.Builder(requireContext())
                        .setTitle("Xóa lịch sử")
                        .setMessage("Xóa toàn bộ lịch sử chat?")
                        .setPositiveButton("Xóa", (d, w) -> {
                            chatHistory.clear();
                            messageList.clear();
                            messageList.add(new AiMessage(
                                    "Đã xóa! Bắt đầu cuộc trò chuyện mới nhé 😊", AiMessage.TYPE_AI));
                            adapter.notifyDataSetChanged();
                        })
                        .setNegativeButton("Hủy", null).show());
    }

    private void showHistoryDialog() {
        if (chatHistory.isEmpty()) {
            new AlertDialog.Builder(requireContext())
                    .setTitle("Lịch sử chat")
                    .setMessage("Chưa có lịch sử. Nhấn nút ✚ để tạo phiên mới.")
                    .setPositiveButton("OK", null).show();
            return;
        }
        String[] items = new String[chatHistory.size()];
        for (int i = 0; i < chatHistory.size(); i++) {
            String title = "Phiên " + (i + 1);
            for (AiMessage m : chatHistory.get(i)) {
                if (m.getType() == AiMessage.TYPE_USER && m.getText() != null) {
                    String t = m.getText();
                    title = t.length() > 35 ? t.substring(0, 35) + "…" : t;
                    break;
                }
            }
            items[i] = (i + 1) + ". " + title;
        }
        new AlertDialog.Builder(requireContext())
                .setTitle("Lịch sử chat")
                .setItems(items, (d, which) -> {
                    if (messageList.size() > 1) chatHistory.add(new ArrayList<>(messageList));
                    messageList.clear();
                    messageList.addAll(chatHistory.get(which));
                    adapter.notifyDataSetChanged();
                    if (!messageList.isEmpty())
                        binding.rcvChat.scrollToPosition(messageList.size() - 1);
                })
                .setNegativeButton("Đóng", null).show();
    }

    private void sendMessage() {
        if (binding == null) return;
        String input = binding.etMessage.getText().toString().trim();
        if (input.isEmpty()) return;
        hideKeyboard();
        messageList.add(new AiMessage(input, AiMessage.TYPE_USER));
        adapter.notifyItemInserted(messageList.size() - 1);
        binding.rcvChat.smoothScrollToPosition(messageList.size() - 1);
        binding.etMessage.setText("");
        binding.btnSend.setEnabled(false);
        binding.etMessage.setEnabled(false);
        final int typingPos = messageList.size();
        messageList.add(new AiMessage("...", AiMessage.TYPE_AI));
        adapter.notifyItemInserted(typingPos);
        binding.rcvChat.smoothScrollToPosition(typingPos);
        handler.postDelayed(() -> {
            if (!isAdded() || binding == null) return;
            if (typingPos < messageList.size()) {
                messageList.remove(typingPos);
                adapter.notifyItemRemoved(typingPos);
            }
            String response = AiEngine.respond(input);
            messageList.add(new AiMessage(response, AiMessage.TYPE_AI));
            adapter.notifyItemInserted(messageList.size() - 1);
            binding.rcvChat.smoothScrollToPosition(messageList.size() - 1);
            binding.btnSend.setEnabled(true);
            binding.etMessage.setEnabled(true);
            binding.etMessage.requestFocus();
        }, 900);
    }

    private void hideKeyboard() {
        View v = getActivity() != null ? getActivity().getCurrentFocus() : null;
        if (v != null) {
            InputMethodManager imm = (InputMethodManager)
                    requireContext().getSystemService(Context.INPUT_METHOD_SERVICE);
            if (imm != null) imm.hideSoftInputFromWindow(v.getWindowToken(), 0);
        }
    }

    @Override public void onDestroyView() {
        handler.removeCallbacksAndMessages(null);
        super.onDestroyView();
        binding = null;
    }
}