package com.example.news.fragments

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.webkit.WebViewClient
import com.example.news100.databinding.FragmentNewsWebViewBinding


class NewsWebViewFragment : Fragment() {

    private lateinit var binding: FragmentNewsWebViewBinding
    private lateinit var webURL: String


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding=FragmentNewsWebViewBinding.inflate(inflater, container, false)






        webURL = arguments?.getString("url").orEmpty()

        Log.d("RKRKRRK",webURL)

        binding.webView.apply {
            webViewClient = WebViewClient()
            settings.javaScriptEnabled = true
            settings.domStorageEnabled = true
            loadUrl(webURL)
        }






        return binding.root
    }


}