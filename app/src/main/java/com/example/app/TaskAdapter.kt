package com.example.app
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TaskAdapter (private val tarefas : MutableList<Task>) :
    RecyclerView.Adapter<TaskAdapter.TaskViewHolder>(){

    class TaskViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView){
        val nome : TextView = itemView.findViewById(R.id.textNome)
        val descricao : TextView = itemView.findViewById(R.id.textDescricao)
        val status : TextView = itemView.findViewById(R.id.textStatus)
        val btnConcluir : Button = itemView.findViewById(R.id.btnConcluir)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) : TaskViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_task, parent, false)
        return TaskViewHolder(view)
    }

    override fun getItemCount(): Int {
        return tarefas.size
    }

    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        val tarefa = tarefas[position]

        holder.nome.text = tarefa.nome
        holder.descricao.text = tarefa.descricao

        if(tarefa.concluida)
        {
            holder.status.text = "Concluida"
        }else{
            holder.status.text = "Pendente"
        }

        holder.btnConcluir.setOnClickListener {
            tarefa.concluida = true
            notifyItemChanged(position)
        }
    }

}