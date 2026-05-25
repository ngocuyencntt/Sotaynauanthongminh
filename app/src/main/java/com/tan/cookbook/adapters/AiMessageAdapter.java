package com.tan.cookbook.adapters;

import android.content.Context;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tan.cookbook.R;
import com.tan.cookbook.models.AiMessage;
import java.util.List;

public class AiMessageAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private static final int VIEW_USER = 0;
    private static final int VIEW_AI   = 1;

    private final List<AiMessage> messages;
    private final Context ctx;

    public AiMessageAdapter(Context ctx, List<AiMessage> messages) {
        this.ctx = ctx;
        this.messages = messages;
    }

    @Override
    public int getItemViewType(int pos) {
        return messages.get(pos).getType() == AiMessage.TYPE_USER ? VIEW_USER : VIEW_AI;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == VIEW_USER) {
            View v = LayoutInflater.from(ctx).inflate(R.layout.item_chat_user, parent, false);
            return new UserMsgVH(v);
        } else {
            View v = LayoutInflater.from(ctx).inflate(R.layout.item_chat_ai, parent, false);
            return new AiMsgVH(v);
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int pos) {
        AiMessage msg = messages.get(pos);
        TextView tvMessage;

        if (holder instanceof UserMsgVH) {
            tvMessage = ((UserMsgVH) holder).tvMessage;
        } else {
            tvMessage = ((AiMsgVH) holder).tvMessage;
        }
        String formatted = simpleMarkdown(msg.getText());

        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.N) {
            tvMessage.setText(Html.fromHtml(formatted, Html.FROM_HTML_MODE_COMPACT));
        } else {
            tvMessage.setText(Html.fromHtml(formatted));
        }
    }

    private String simpleMarkdown(String text) {
        if (text == null) return "";
        text = text.replaceAll("\\*\\*(.*?)\\*\\*", "<b>$1</b>");
        text = text.replaceAll("\\*(.*?)\\*", "<i>$1</i>");
        text = text.replace("\n", "<br>");
        return text;
    }

    @Override
    public int getItemCount() {
        return messages != null ? messages.size() : 0;
    }

    static class UserMsgVH extends RecyclerView.ViewHolder {
        TextView tvMessage;
        UserMsgVH(@NonNull View v) {
            super(v);
            tvMessage = v.findViewById(R.id.tv_message);
        }
    }

    static class AiMsgVH extends RecyclerView.ViewHolder {
        TextView tvMessage;
        AiMsgVH(@NonNull View v) {
            super(v);
            tvMessage = v.findViewById(R.id.tv_message);
        }
    }
}