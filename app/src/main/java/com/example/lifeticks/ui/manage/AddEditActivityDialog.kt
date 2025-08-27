package com.example.lifeticks.ui.manage

import android.app.Dialog
import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.DialogFragment
import androidx.fragment.app.viewModels
import com.example.lifeticks.data.entity.TrackedActivity
import com.example.lifeticks.databinding.DialogAddEditActivityBinding

class AddEditActivityDialog : DialogFragment() {

	private var _binding: DialogAddEditActivityBinding? = null
	private val binding get() = _binding!!
	private val viewModel: ManageActivitiesViewModel by viewModels({ requireParentFragment() })

	override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        _binding = DialogAddEditActivityBinding.inflate(LayoutInflater.from(requireContext()))
        val existingId = arguments?.getLong(ARG_ID)
        val existingName = arguments?.getString(ARG_NAME)
        val existingColor = arguments?.getString(ARG_COLOR)
        var selectedColor = (existingColor?.let { runCatching { Color.parseColor(it) }.getOrNull() } ?: randomColor())
		binding.previewColor.setBackgroundColor(selectedColor)
        if (!existingName.isNullOrEmpty()) {
            binding.inputName.setText(existingName)
        }
		binding.buttonPickColor.setOnClickListener {
            selectedColor = randomColor()
			binding.previewColor.setBackgroundColor(selectedColor)
		}
		return AlertDialog.Builder(requireContext())
            .setTitle(if (existingId != null) "Edit Activity" else "Add Activity")
			.setView(binding.root)
			.setPositiveButton("Save") { _, _ ->
				val name = binding.inputName.text?.toString()?.trim().orEmpty()
				if (name.isNotEmpty()) {
                    val colorHex = String.format("#%06X", 0xFFFFFF and selectedColor)
                    if (existingId != null) viewModel.update(existingId, name, colorHex) else viewModel.create(name, colorHex)
				}
			}
			.setNegativeButton("Cancel", null)
			.create()
	}

	override fun onDestroyView() {
		super.onDestroyView()
		_binding = null
	}

    private fun randomColor(): Int {
        val rnd = java.util.Random()
        val r = 100 + rnd.nextInt(156)
        val g = 100 + rnd.nextInt(156)
        val b = 100 + rnd.nextInt(156)
        return Color.rgb(r, g, b)
    }

    companion object {
        private const val ARG_ID = "arg_id"
        private const val ARG_NAME = "arg_name"
        private const val ARG_COLOR = "arg_color"
        fun newInstance(id: Long, name: String, color: String): AddEditActivityDialog = AddEditActivityDialog().apply {
            arguments = Bundle().apply {
                putLong(ARG_ID, id)
                putString(ARG_NAME, name)
                putString(ARG_COLOR, color)
            }
        }
    }
}

