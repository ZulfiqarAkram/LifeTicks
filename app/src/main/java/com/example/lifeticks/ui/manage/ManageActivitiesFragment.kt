package com.example.lifeticks.ui.manage

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.appcompat.app.AlertDialog
import com.example.lifeticks.databinding.FragmentManageActivitiesBinding

class ManageActivitiesFragment : Fragment() {

	private var _binding: FragmentManageActivitiesBinding? = null
	private val binding get() = _binding!!
	private val viewModel: ManageActivitiesViewModel by viewModels()
	private lateinit var adapter: ManageActivitiesListAdapter

	override fun onCreateView(
		inflater: LayoutInflater,
		container: ViewGroup?,
		savedInstanceState: Bundle?
	): View {
		_binding = FragmentManageActivitiesBinding.inflate(inflater, container, false)
		return binding.root
	}

	override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
		super.onViewCreated(view, savedInstanceState)
        adapter = ManageActivitiesListAdapter(
            onToggleActive = { id, active -> viewModel.setActive(id, active) },
            onDelete = { item ->
                AlertDialog.Builder(requireContext())
                    .setTitle("Delete activity?")
                    .setMessage("This will remove the activity. Existing logs will be excluded from stats.")
                    .setPositiveButton("Delete") { _, _ -> viewModel.delete(item) }
                    .setNegativeButton("Cancel", null)
                    .show()
            },
            onEdit = { item -> AddEditActivityDialog.newInstance(item.id, item.name, item.color).show(childFragmentManager, "edit_activity") }
        )
		binding.recycler.layoutManager = LinearLayoutManager(requireContext())
		binding.recycler.adapter = adapter
        if (arguments?.getBoolean("open_add_dialog", false) == true) {
            view.post { AddEditActivityDialog().show(childFragmentManager, "add_activity") }
        }
		viewModel.uiState.observe(viewLifecycleOwner) { adapter.submitList(it) }
	}

	override fun onDestroyView() {
		super.onDestroyView()
		_binding = null
	}
}

