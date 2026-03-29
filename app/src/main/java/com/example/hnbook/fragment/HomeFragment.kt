package com.example.hnbook.fragment

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.hnbook.R
import com.example.hnbook.adapter.SliderAdapter
import com.example.hnbook.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    // Chuyển 2 biến này vào trong class
    private lateinit var sliderHandler: Handler
    private lateinit var sliderRunnable: Runnable

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val imageList = listOf(
            R.drawable.slide,
            R.drawable.slide1,
            R.drawable.slide
        )

        val adapter = SliderAdapter(imageList)
        binding.viewPagerHome.adapter = adapter

        // Hiệu ứng transformer
        binding.viewPagerHome.setPageTransformer { page, position ->
            val r = 1 - Math.abs(position)
            page.scaleY = 0.85f + r * 0.15f
        }

        // Khởi tạo Handler và Runnable
        sliderHandler = Handler(Looper.getMainLooper())
        sliderRunnable = object : Runnable {
            override fun run() {
                val currentItem = binding.viewPagerHome.currentItem
                val nextItem = if (currentItem == imageList.size - 1) 0 else currentItem + 1
                binding.viewPagerHome.setCurrentItem(nextItem, true)

                // Tiếp tục lập lịch cho lần sau
                sliderHandler.postDelayed(this, 3000)
            }
        }
    }

    // Bắt đầu chạy slide khi Fragment hiển thị
    override fun onResume() {
        super.onResume()
        if (::sliderRunnable.isInitialized) {
            sliderHandler.postDelayed(sliderRunnable, 3000)
        }
    }

    override fun onPause() {
        super.onPause()
        if (::sliderHandler.isInitialized) {
            sliderHandler.removeCallbacks(sliderRunnable)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

}