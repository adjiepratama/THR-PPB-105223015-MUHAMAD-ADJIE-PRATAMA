package com.adjiepratama.aplikasiadjiepratama

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.adjiepratama.aplikasiadjiepratama.databinding.FragmentAnnouncementDetailBinding

class AnnouncementDetailFragment : Fragment() {
    private var _binding: FragmentAnnouncementDetailBinding? = null
    private val binding get() = _binding!!
    private val viewModel: HomeViewModel by activityViewModels() // Share VM dengan Home

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentAnnouncementDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Menerima ID dari Bundle
        val announcementId = arguments?.getInt("announcementId") ?: -1
        val announcement = viewModel.announcements.find { it.id == announcementId }

        binding.apply {
            tvDetailTitle.text = announcement?.title
            tvDetailDate.text = announcement?.date
            tvDetailCategory.text = announcement?.category
            tvDetailContent.text = announcement?.content

            btnBack.setOnClickListener {
                findNavController().navigateUp() // Tombol Back mengembalikan ke Home
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}