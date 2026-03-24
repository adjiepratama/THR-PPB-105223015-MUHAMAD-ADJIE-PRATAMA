package com.adjiepratama.aplikasiadjiepratama

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.adjiepratama.aplikasiadjiepratama.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    // Properti ini hanya valid antara onCreateView dan onDestroyView
    private val binding get() = _binding!!

    // Inisialisasi ViewModel
    private val viewModel: HomeViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Setup Adapter dan klik navigasi menggunakan Bundle (sebagai pengganti Safe Args)
        val adapter = AnnouncementAdapter { id ->
            val bundle = Bundle().apply {
                putInt("announcementId", id)
            }
            findNavController().navigate(R.id.action_homeFragment_to_detailFragment, bundle)
        }

        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView.adapter = adapter

        // Memasukkan data statis dari ViewModel ke Adapter
        adapter.submitList(viewModel.announcements)

        // Kirim data ke ProfileFragment
        parentFragmentManager.setFragmentResult("requestKey", Bundle().apply {
            putString("namaMhs", "Muhammad Adjie Pratama")
        })
    }

    override fun onDestroyView() {
        super.onDestroyView()
        // Wajib di-null-kan untuk menghindari memory leak (Sesuai kriteria PDF 2.4)
        _binding = null
    }
}