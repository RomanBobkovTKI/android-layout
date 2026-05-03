package com.example.layout_android

import android.os.Bundle
import android.view.View
import android.widget.FrameLayout
import androidx.compose.ui.platform.ComposeView
import androidx.fragment.app.Fragment

class DpFragment : Fragment(R.layout.fragment_dp) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val composeView = ComposeView(requireContext()).apply {
            setContent {
                DpDemoScreen()
            }
        }

        val container = view.findViewById<FrameLayout>(R.id.compose_container)
        container.addView(composeView)
    }
}