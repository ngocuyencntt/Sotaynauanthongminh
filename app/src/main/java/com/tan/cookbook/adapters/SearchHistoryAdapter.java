package com.tan.cookbook.adapters;

import android.view.*;
import android.widget.*;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tan.cookbook.R;
import com.tan.cookbook.models.SearchHistory;
import java.util.ArrayList;
import java.util.List;

public class SearchHistoryAdapter extends RecyclerView.Adapter<SearchHistoryAdapter.VH> {

    public interface OnItemClickListener {
        void onItemClick(String query);
        void onDeleteClick(SearchHistory item);
    }
    private List<SearchHistory> list;
    private OnItemClickListener listener;
    public SearchHistoryAdapter(List<SearchHistory> list) {
        this.list = list != null ? list : new ArrayList<>();
    }

    public SearchHistoryAdapter() {
        this.list = new ArrayList<>();
    }

    public void setListener(OnItemClickListener l) { this.listener = l; }

    public void updateList(List<SearchHistory> newList) {
        this.list = newList != null ? newList : new ArrayList<>();
        notifyDataSetChanged();
    }

    @NonNull @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_search_history, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int pos) {
        SearchHistory sh = list.get(pos);
        h.tvQuery.setText(sh.getQuery());
        h.itemView.setOnClickListener(v -> { if (listener != null) listener.onItemClick(sh.getQuery()); });
        h.btnDelete.setOnClickListener(v -> { if (listener != null) listener.onDeleteClick(sh); });
    }

    @Override public int getItemCount() { return list != null ? list.size() : 0; }

    static class VH extends RecyclerView.ViewHolder {
        TextView tvQuery;
        ImageButton btnDelete;
        VH(@NonNull View v) {
            super(v);
            tvQuery   = v.findViewById(R.id.tv_query);
            btnDelete = v.findViewById(R.id.btn_delete);
        }
    }
}