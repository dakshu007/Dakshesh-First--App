package com.dakshesh.portfolio.ui.home

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.AnimationUtils
import androidx.fragment.app.Fragment
import com.dakshesh.portfolio.R
import com.dakshesh.portfolio.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupClickListeners()
        startAnimations()
    }

    private fun startAnimations() {
        val slideUp = AnimationUtils.loadAnimation(requireContext(), R.anim.slide_up_fade)
        binding.heroCard.startAnimation(slideUp)

        val slideUp2 = AnimationUtils.loadAnimation(requireContext(), R.anim.slide_up_fade_delay)
        binding.summaryCard.startAnimation(slideUp2)
        binding.statsCard.startAnimation(slideUp2)
        binding.achievementCard.startAnimation(slideUp2)
        binding.contactCard.startAnimation(slideUp2)
    }

    private fun setupClickListeners() {
        // Email
        binding.btnEmail.setOnClickListener {
            val intent = Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse("mailto:Daksheshbabu@gmail.com")
            }
            startActivity(intent)
        }

        // Phone
        binding.btnPhone.setOnClickListener {
            val intent = Intent(Intent.ACTION_DIAL).apply {
                data = Uri.parse("tel:+918778481650")
            }
            startActivity(intent)
        }

        // LinkedIn
        binding.btnLinkedIn.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.linkedin.com/in/dakshesh-b"))
            startActivity(intent)
        }

        // Portfolio website
        binding.btnPortfolio.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://daksheshb-portfolio.netlify.app/"))
            startActivity(intent)
        }

        // Cartrabbit company
        binding.btnCompany.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.cartrabbit.io/"))
            startActivity(intent)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
