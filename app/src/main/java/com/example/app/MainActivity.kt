package com.example.app

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button
import android.widget.EditText
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {
        private lateinit var recyclerView: RecyclerView
        private lateinit var adapter: TaskAdapter

        private val listaTarefas = mutableListOf<Task>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val nome = findViewById<EditText>(R.id.edt_NomeTarefa)
        val descricao = findViewById<EditText>(R.id.edt_Descricao)
        val btnAdicionar = findViewById<Button>(R.id.btn_Adicionar)

        recyclerView = findViewById(R.id.recyclerTarefas)
        recyclerView.layoutManager = LinearLayoutManager(this)

        adapter = TaskAdapter(listaTarefas)
        recyclerView.adapter = adapter

        btnAdicionar.setOnClickListener {
            val novaTarefa = Task(
                nome.text.toString(),
                descricao.text.toString()
            )

            listaTarefas.add(novaTarefa)

            adapter.notifyItemInserted(listaTarefas.size - 1)

            nome.text.clear()
            descricao.text.clear()
        }
        listaTarefas.add(Task("Comprar pao", "Í na padaria e compra"))

    }
    }
