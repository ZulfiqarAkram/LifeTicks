package com.example.lifeticks.ui.about

import android.content.pm.PackageManager
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.lifeticks.databinding.FragmentAboutBinding

class AboutFragment : Fragment() {

    private var _binding: FragmentAboutBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAboutBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val context = requireContext()
        val pm = context.packageManager
        val packageName = context.packageName
        val versionName = try {
            val info = pm.getPackageInfo(packageName, 0)
            info.versionName ?: ""
        } catch (_: PackageManager.NameNotFoundException) { "" }

        binding.textAppName.text = getString(com.example.lifeticks.R.string.app_name)
        binding.textAppVersion.text = versionName
        binding.textAppDescription.text = getString(com.example.lifeticks.R.string.app_full_description)

        // Static developer info per request
        binding.textDevName.text = "Zulfiqar Arkram"
        binding.textDevWhatsapp.text = "+92 3448127902"
        binding.textDevEmail.text = "zulfiqar1152@hotmail.com"
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

