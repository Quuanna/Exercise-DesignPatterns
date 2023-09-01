package com.example.designpatternsexercicse

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView.LayoutManager
import com.example.designpatternsexercicse.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private var _binding: ActivityMainBinding? = null
    private val binding get() = _binding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding?.root)

        initView()
    }

    private fun initView() {
        val linearLayoutManager = LinearLayoutManager(this)
        val itemDecoration = DividerItemDecoration(this, DividerItemDecoration.VERTICAL)
        val myAdapter = RecycleAdapter(setListArray())
        linearLayoutManager.orientation = LinearLayoutManager.VERTICAL
        binding?.recycleView?.run {
            layoutManager =linearLayoutManager
            addItemDecoration(itemDecoration)
            adapter = myAdapter
        }

        myAdapter.addItemClickEventListener { position ->
            // TODO
        }
    }

    private fun setListArray(): List<String> {
        return listOf()
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}