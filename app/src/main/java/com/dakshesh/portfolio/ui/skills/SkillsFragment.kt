package com.dakshesh.portfolio.ui.skills

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.content.res.ColorStateList
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import com.dakshesh.portfolio.R
import com.dakshesh.portfolio.databinding.FragmentSkillsBinding
import com.dakshesh.portfolio.model.DataProvider
import com.google.android.material.chip.Chip
import com.google.android.material.chip.ChipGroup

class SkillsFragment : Fragment() {

    private var _binding: FragmentSkillsBinding? = null
    private val binding get() = _binding!!

    private val categoryOrder = listOf("Design", "UX", "Development", "Strategy", "Tools")

    private val categoryColors = mapOf(
        "Design"      to R.color.chip_design,
        "UX"          to R.color.chip_ux,
        "Development" to R.color.chip_dev,
        "Strategy"    to R.color.chip_strategy,
        "Tools"       to R.color.chip_tools
    )

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSkillsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val grouped = DataProvider.getSkills().groupBy { it.category }
        for (category in categoryOrder) {
            val skillsInCategory = grouped[category] ?: continue
            val colorRes = categoryColors[category] ?: R.color.colorPrimary
            addSection(category, skillsInCategory.map { it.name }, colorRes)
        }
        addSection(
            "Tools & Technologies",
            listOf("React", "Figma", "WordPress", "Elementor", "Ahrefs",
                   "HTML", "CSS", "JavaScript", "Custom CSS", "Schema Markup"),
            R.color.chip_tools
        )
    }

    private fun addSection(title: String, items: List<String>, colorRes: Int) {
        val ctx = requireContext()
        val textColor   = ContextCompat.getColor(ctx, colorRes)
        val bgColor     = blendAlpha(textColor, 0.12f)
        val borderColor = blendAlpha(textColor, 0.40f)

        val header = LayoutInflater.from(ctx)
            .inflate(R.layout.item_skill_header, binding.skillsContainer, false) as TextView
        header.text = title
        header.setTextColor(textColor)
        binding.skillsContainer.addView(header)

        val chipGroup = ChipGroup(ctx).apply {
            val lp = ViewGroup.MarginLayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
            lp.setMargins(0, 8, 0, 28)
            layoutParams = lp
            chipSpacingHorizontal = 8
            chipSpacingVertical   = 8
        }

        for (item in items) {
            val chip = Chip(ctx).apply {
                text        = item
                isClickable = false
                isCheckable = false
                chipBackgroundColor = ColorStateList.valueOf(bgColor)
                setTextColor(textColor)
                chipStrokeColor = ColorStateList.valueOf(borderColor)
                chipStrokeWidth = 1.5f
                textSize = 12f
            }
            chipGroup.addView(chip)
        }
        binding.skillsContainer.addView(chipGroup)
    }

    private fun blendAlpha(color: Int, factor: Float): Int {
        val a = (Color.alpha(color) * factor).toInt().coerceIn(0, 255)
        return Color.argb(a, Color.red(color), Color.green(color), Color.blue(color))
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
