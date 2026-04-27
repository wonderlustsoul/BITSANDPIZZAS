package com.example.bitsandpizzas

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.RadioButton
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.bitsandpizzas.databinding.FragmentOrderBinding
import com.google.android.material.snackbar.Snackbar

class OrderFragment : Fragment() {
    private var _binding: FragmentOrderBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentOrderBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.fab.setOnClickListener {
            val pizzaId = binding.pizzaGroup.checkedRadioButtonId
            if (pizzaId == -1) {
                Toast.makeText(context, getString(R.string.no_pizza_selected), Toast.LENGTH_SHORT).show()
            } else {
                val pizzaType = view.findViewById<RadioButton>(pizzaId).text
                
                val toppings = mutableListOf<String>()
                if (binding.chipCheese.isChecked) toppings.add(getString(R.string.topping_cheese))
                if (binding.chipOlives.isChecked) toppings.add(getString(R.string.topping_olives))
                if (binding.chipMushrooms.isChecked) toppings.add(getString(R.string.topping_mushrooms))

                val orderText = if (toppings.isEmpty()) {
                    "Order: $pizzaType"
                } else {
                    "Order: $pizzaType with ${toppings.joinToString(", ")}"
                }

                Snackbar.make(binding.root, orderText, Snackbar.LENGTH_LONG).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}