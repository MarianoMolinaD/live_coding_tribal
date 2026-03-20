package com.example.live_coding_tribal.presentation.ui

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModel
import com.example.live_coding_tribal.databinding.ActivityMainBinding
import com.example.live_coding_tribal.presentation.viewmodel.JokesViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlin.collections.get

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val viewModel : JokesViewModel by viewModels()
    private var selectedCategory : String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val spinner = binding.sCategory

        viewModel.categories.observe(this){ categories ->
            val list = categories.toMutableList()

            val adapter = ArrayAdapter(
                this,
                android.R.layout.simple_spinner_item,
                list
            )

            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)

            spinner.adapter = adapter

        }
        viewModel.getAllCategories()
    }
}