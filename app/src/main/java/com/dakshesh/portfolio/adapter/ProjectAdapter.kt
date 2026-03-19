package com.dakshesh.portfolio.adapter

import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.dakshesh.portfolio.databinding.ItemProjectBinding
import com.dakshesh.portfolio.model.Project

class ProjectAdapter(private val projects: List<Project>) :
    RecyclerView.Adapter<ProjectAdapter.ProjectViewHolder>() {

    inner class ProjectViewHolder(val binding: ItemProjectBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProjectViewHolder {
        val binding = ItemProjectBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ProjectViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ProjectViewHolder, position: Int) {
        val project = projects[position]
        with(holder.binding) {
            tvProjectInitial.text = project.initial
            tvProjectName.text = project.name
            tvProjectType.text = project.type
            tvProjectDescription.text = project.description
            tvProjectBadge.text = project.icon

            val color = ContextCompat.getColor(root.context, project.colorRes)
            projectAvatarBg.setBackgroundColor(color)

            // Show/hide website button
            if (project.websiteUrl != null) {
                btnProjectWebsite.visibility = View.VISIBLE
                btnProjectWebsite.setOnClickListener {
                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(project.websiteUrl))
                    root.context.startActivity(intent)
                }
            } else {
                btnProjectWebsite.visibility = View.GONE
            }

            btnProjectView.setOnClickListener {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(project.mainUrl))
                root.context.startActivity(intent)
            }

            root.setOnClickListener {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(project.mainUrl))
                root.context.startActivity(intent)
            }
        }
    }

    override fun getItemCount() = projects.size
}
