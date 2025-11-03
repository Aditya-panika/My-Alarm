package com.example.myalarm

import android.view.LayoutInflater    import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.switchmaterial.SwitchMaterial
import java.text.SimpleDateFormat
import java.util.*

class AlarmAdapter(
    private val alarms: MutableList<Alarm>,
    private val onToggle: (Alarm) -> Unit
) : RecyclerView.Adapter<AlarmAdapter.AlarmViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AlarmViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_alarm, parent, false)
        return AlarmViewHolder(view)
    }

    override fun onBindViewHolder(holder: AlarmViewHolder, position: Int) {
        val alarm = alarms[position]
        holder.bind(alarm, onToggle)
    }

    override fun getItemCount() = alarms.size

    class AlarmViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvAlarmTime: TextView = itemView.findViewById(R.id.tvAlarmTime)
        private val switchAlarm: SwitchMaterial = itemView.findViewById(R.id.switchAlarm)

        fun bind(alarm: Alarm, onToggle: (Alarm) -> Unit) {
            val sdf = SimpleDateFormat("hh:mm a", Locale.getDefault())
            tvAlarmTime.text = sdf.format(Date(alarm.timeInMillis))


            switchAlarm.setOnCheckedChangeListener(null)
            switchAlarm.isChecked = alarm.isEnabled


            switchAlarm.setOnCheckedChangeListener { _, isChecked ->
                alarm.isEnabled = isChecked
                onToggle(alarm)
            }
        }
    }
}

