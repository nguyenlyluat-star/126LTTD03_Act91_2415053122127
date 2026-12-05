package com.ute.kt03_2415053122127

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.dieuchuyenluot.adapter.TheLuotAdapter
class MainActivity : AppCompatActivity() {

    private lateinit var edtMaQuay: EditText
    private lateinit var edtHoTen: EditText
    private lateinit var edtSoLuot: EditText
    private lateinit var btnThem: Button
}
private lateinit var txtDangChon: TextView
private lateinit var rvThe: RecyclerView
edtMaQuay = findViewById(R.id.edtMaQuay)
edtHoTen = findViewById(R.id.edtHoTen)
edtSoLuot = findViewById(R.id.edtSoLuot)
btnThem = findViewById(R.id.btnThem)