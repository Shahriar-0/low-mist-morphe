package app.lowmist.extension.telegramx.names;

import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;

import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

import app.lowmist.extension.telegramx.settings.BaseSettingsActivity;
import app.lowmist.extension.telegramx.tdlib.ChatStore;
import app.lowmist.extension.telegramx.tdlib.ChatStore.ChatInfo;
import app.morphe.extension.shared.Logger;
import app.morphe.extension.shared.ResourceUtils;
import app.morphe.extension.shared.ui.Dim;

/**
 * Lists the channels and groups of the user. The ones with a custom name are first.
 */
public final class CustomNamesActivity extends BaseSettingsActivity {

    private final List<ChatInfo> shownChats = new ArrayList<>();
    private final ChatAdapter adapter = new ChatAdapter();
    private EditText search;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        try {
            setTitle(ResourceUtils.getString("lowmist_custom_names_title"));

            search = new EditText(this);
            search.setSingleLine(true);
            search.setHint(ResourceUtils.getString("lowmist_custom_names_search"));
            search.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence text, int start, int count, int after) {
                }

                @Override
                public void onTextChanged(CharSequence text, int start, int before, int count) {
                }

                @Override
                public void afterTextChanged(Editable text) {
                    updateList();
                }
            });

            TextView empty = new TextView(this);
            empty.setText(ResourceUtils.getString("lowmist_custom_names_empty"));
            empty.setGravity(Gravity.CENTER);
            empty.setPadding(Dim.dp(24), Dim.dp(24), Dim.dp(24), Dim.dp(24));

            ListView list = new ListView(this);
            list.setAdapter(adapter);
            list.setEmptyView(empty);
            list.setOnItemClickListener((parent, view, position, id) ->
                    CustomNameDialog.show(this, shownChats.get(position).id, this::updateList));

            LinearLayout layout = new LinearLayout(this);
            layout.setOrientation(LinearLayout.VERTICAL);
            LinearLayout.LayoutParams searchLayout = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            searchLayout.setMargins(Dim.dp(16), Dim.dp(8), Dim.dp(16), 0);
            layout.addView(search, searchLayout);
            layout.addView(empty);
            layout.addView(list, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1));
            setContentView(layout);

            updateList();
        } catch (Exception ex) {
            Logger.printException(() -> "onCreate failure", ex);
        }
    }

    private void updateList() {
        shownChats.clear();
        shownChats.addAll(filterAndSort(ChatStore.getAll(), search.getText().toString()));
        adapter.notifyDataSetChanged();
    }

    static List<ChatInfo> filterAndSort(List<ChatInfo> chats, String query) {
        String text = query.trim().toLowerCase(Locale.ROOT);
        List<ChatInfo> result = new ArrayList<>();
        for (ChatInfo chat : chats) {
            String customName = CustomNames.get(chat.id);
            if (chat.title.toLowerCase(Locale.ROOT).contains(text)
                    || (customName != null && customName.toLowerCase(Locale.ROOT).contains(text))) {
                result.add(chat);
            }
        }

        Collections.sort(result, (first, second) -> {
            boolean firstNamed = CustomNames.get(first.id) != null;
            boolean secondNamed = CustomNames.get(second.id) != null;
            return firstNamed == secondNamed
                    ? first.title.compareToIgnoreCase(second.title)
                    : firstNamed ? -1 : 1;
        });
        return result;
    }

    private final class ChatAdapter extends BaseAdapter {
        @Override
        public int getCount() {
            return shownChats.size();
        }

        @Override
        public ChatInfo getItem(int position) {
            return shownChats.get(position);
        }

        @Override
        public long getItemId(int position) {
            return getItem(position).id;
        }

        @Override
        public View getView(int position, @Nullable View oldView, ViewGroup parent) {
            LinearLayout row = oldView instanceof LinearLayout layout ? layout : createRow();
            TextView title = (TextView) row.getChildAt(0);
            TextView summary = (TextView) row.getChildAt(1);

            ChatInfo chat = getItem(position);
            String customName = CustomNames.get(chat.id);
            title.setText(customName != null ? customName : chat.title);
            title.setTypeface(null, customName != null ? Typeface.BOLD : Typeface.NORMAL);
            summary.setText(customName != null
                    ? chat.title
                    : ResourceUtils.getString(chat.isChannel ? "lowmist_channel" : "lowmist_group"));
            return row;
        }

        private LinearLayout createRow() {
            LinearLayout row = new LinearLayout(CustomNamesActivity.this);
            row.setOrientation(LinearLayout.VERTICAL);
            row.setPadding(Dim.dp(20), Dim.dp(12), Dim.dp(20), Dim.dp(12));
            row.addView(createText(16, 1f));
            row.addView(createText(13, 0.7f));
            return row;
        }

        private TextView createText(int size, float alpha) {
            TextView view = new TextView(CustomNamesActivity.this);
            view.setTextSize(TypedValue.COMPLEX_UNIT_SP, size);
            view.setAlpha(alpha);
            view.setSingleLine(true);
            view.setEllipsize(TextUtils.TruncateAt.END);
            return view;
        }
    }
}
