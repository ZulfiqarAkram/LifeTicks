package com.example.lifeticks.ui.stats

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.example.lifeticks.R
import com.example.lifeticks.databinding.FragmentStatsBinding
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.lifeticks.ui.stats.list.StatsAdapter

class StatsFragment : Fragment() {

	private var _binding: FragmentStatsBinding? = null
	private val binding get() = _binding!!
    private val viewModel: StatsViewModel by viewModels()
    private lateinit var adapter: StatsAdapter

	override fun onCreateView(
		inflater: LayoutInflater,
		container: ViewGroup?,
		savedInstanceState: Bundle?
	): View {
		_binding = FragmentStatsBinding.inflate(inflater, container, false)
		return binding.root
	}

	override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
		super.onViewCreated(view, savedInstanceState)
        val ranges = Range.values().map { it.name }
        binding.spinnerRange.adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item, ranges)
        binding.spinnerRange.setSelection(ranges.indexOf(Range.MONTH.name))
        binding.spinnerRange.onItemSelectedListener = object : android.widget.AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: android.widget.AdapterView<*>, view: View?, position: Int, id: Long) {
                viewModel.setRange(Range.values()[position])
            }
            override fun onNothingSelected(parent: android.widget.AdapterView<*>) {}
        }
        adapter = StatsAdapter()
        binding.recyclerStats.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerStats.adapter = adapter
        viewModel.uiState.observe(viewLifecycleOwner) { state ->
            val nonZero = state.counts.filter { it.count > 0 }
            adapter.submit(nonZero)
            binding.emptyView.visibility = if (nonZero.isEmpty()) View.VISIBLE else View.GONE
        }
	}


	override fun onDestroyView() {
		super.onDestroyView()
		_binding = null
	}
}

