package com.example.drillproject2

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import com.example.drillproject2.databinding.FragmentBlank2Binding

class BlankFragment2 : Fragment() {
    private lateinit var bind : FragmentBlank2Binding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        bind = FragmentBlank2Binding.inflate(inflater, container, false)

        return bind.root
    }

//    companion object {
//        @JvmStatic
//        fun newInstance(param1: String, param2: String) =
//            BlankFragment2().apply {
//                arguments = Bundle().apply {
//                }
//            }
//    }
}