package com.example.java_dz;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;

public class UserAdapter extends BaseAdapter {

    private Context context;
    private List<User> users;
    private LayoutInflater inflater;

    public UserAdapter(Context context, List<User> users) {
        this.context = context;
        this.users = users;
        this.inflater = LayoutInflater.from(context);
    }

    @Override
    public int getCount() {
        return users.size();
    }

    @Override
    public Object getItem(int position) {
        return users.get(position);
    }

    @Override
    public long getItemId(int position) {
        return users.get(position).getId();
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        ViewHolder holder;

        if (convertView == null) {
            convertView = inflater.inflate(R.layout.item_user, parent, false);

            holder = new ViewHolder();
            holder.ivAvatar = convertView.findViewById(R.id.ivAvatar);
            holder.tvUserName = convertView.findViewById(R.id.tvUserName);
            holder.tvUserId = convertView.findViewById(R.id.tvUserId);
            holder.ivStatusIcon = convertView.findViewById(R.id.ivStatusIcon);
            holder.tvStatusText = convertView.findViewById(R.id.tvStatusText);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        User user = users.get(position);

        holder.ivAvatar.setImageResource(user.getAvatarRes());
        holder.tvUserName.setText(user.getName());
        holder.tvUserId.setText("ID: " + user.getId());

        if (user.isOnline()) {
            holder.ivStatusIcon.setImageResource(R.drawable.ic_online_green);
            holder.tvStatusText.setText(context.getString(R.string.online));
        } else {
            holder.ivStatusIcon.setImageResource(R.drawable.ic_offline_gray);
            holder.tvStatusText.setText(context.getString(R.string.offline));
        }

        return convertView;
    }

    private static class ViewHolder {
        ImageView ivAvatar;
        TextView tvUserName;
        TextView tvUserId;
        ImageView ivStatusIcon;
        TextView tvStatusText;
    }
}
