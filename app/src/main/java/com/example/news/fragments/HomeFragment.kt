package com.example.news.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.news.adapters.RecyclerViewAdapter
import com.example.news.model.Article
import com.example.news.utils.ConstantData
import com.example.news.viewModel.FragmentHomeViewModel
import com.example.news.adapters.AdapterOfHome
import com.example.news100.R
import com.example.news100.databinding.FragmentHomeBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class HomeFragment : Fragment() {

    private lateinit var binding: FragmentHomeBinding
    private val viewModel: FragmentHomeViewModel by viewModels()
    private var newsList: ArrayList<Article>? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentHomeBinding.inflate(inflater, container, false)


        // Category RecyclerView
        binding.recyclerView.adapter = RecyclerViewAdapter(
            ConstantData.getNewsTopicList(),
            ::onCategoryItemClick
        )

        // Observe data from ViewModel
        viewModel.newsList.observe(viewLifecycleOwner) { articles ->
            if (articles.isNullOrEmpty()) {
                // Empty state
                binding.progressBar.visibility = View.VISIBLE
                binding.viewpager.adapter = null
                // Optionally यहाँ आप "No Data Found" का message दिखा सकते हो
            } else {
                // Success state
                binding.progressBar.visibility = View.GONE
                newsList = ArrayList(articles)
                binding.viewpager.adapter =
                    AdapterOfHome(requireContext(), newsList!!, ::goToWebView)
            }
        }

        // Initial load

        return binding.root
    }

    fun goToWebView(url: String) {
        val bundle = Bundle().apply {
            putString("url", url)
        }
        findNavController().navigate(R.id.action_homeFragment_to_newsWebViewFragment, bundle)
    }

    fun onCategoryItemClick(query: String) {
        viewModel.fetchNews(query)
    }
}
