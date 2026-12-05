package com.ute.kt03_2415053122127
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.dieuchuyenluot.R
import com.example.dieuchuyenluot.model.TheLuot
class TheLuotAdapter(
    private val dsThe: List<TheLuot>,
    private val onItemClick: (String) -> Unit
) : RecyclerView.Adapter<TheLuotAdapter.TheViewHolder>() {
    inner class TheViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val txtThongTinChinh: TextView = itemView.findViewById(R.id.txtThongTinChinh)
        val txtThongTinPhu: TextView = itemView.findViewById(R.id.txtThongTinPhu)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TheViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_the_luot, parent, false)
        return TheViewHolder(view)
    }
    
    }
}
