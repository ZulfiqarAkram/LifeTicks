package com.example.lifeticks.ui.daily

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.GridLayoutManager
import com.example.lifeticks.databinding.FragmentDailyLogBinding
import com.example.lifeticks.ui.common.DateUtils

class DailyLogFragment : Fragment() {

	private var _binding: FragmentDailyLogBinding? = null
	private val binding get() = _binding!!
	private val viewModel: DailyLogViewModel by viewModels()
	private lateinit var adapter: DailyActivitiesAdapter

	override fun onCreateView(
		inflater: LayoutInflater,
		container: ViewGroup?,
		savedInstanceState: Bundle?
	): View {
		_binding = FragmentDailyLogBinding.inflate(inflater, container, false)
		return binding.root
	}

	override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
		super.onViewCreated(view, savedInstanceState)
		adapter = DailyActivitiesAdapter { activityId ->
			viewModel.toggleActivity(activityId)
		}
		binding.recyclerActivities.layoutManager = GridLayoutManager(requireContext(), 2)
		binding.recyclerActivities.adapter = adapter

		binding.buttonPrev.setOnClickListener { viewModel.goToPreviousDay() }
		binding.buttonNext.setOnClickListener { viewModel.goToNextDay() }

        viewModel.uiState.observe(viewLifecycleOwner) { state ->
            binding.textDate.text = DateUtils.formatDisplay(state.date)
			adapter.submit(state)
			binding.emptyView.isVisible = state.activities.isEmpty()
		}

        binding.textDate.setOnClickListener {
            val today = java.time.LocalDate.now()
            val picker = android.app.DatePickerDialog(
                requireContext(),
                { _, year, month, dayOfMonth ->
                    viewModel.setDate(java.time.LocalDate.of(year, month + 1, dayOfMonth))
                },
                today.year, today.monthValue - 1, today.dayOfMonth
            )
            picker.show()
        }
	}

	override fun onDestroyView() {
		super.onDestroyView()
		_binding = null
	}
}

