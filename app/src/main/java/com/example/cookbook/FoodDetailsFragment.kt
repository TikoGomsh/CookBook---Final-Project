package com.example.cookbook

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView

class FoodDetailsFragment : Fragment() {

    companion object {
        private const val ARG_NAME = "name"
        private const val ARG_DESCRIPTION = "description"
        private const val ARG_IMAGE = "image"

        fun newInstance(food: FoodEntity): FoodDetailsFragment {
            val fragment = FoodDetailsFragment()
            val bundle = Bundle()
            bundle.putString(ARG_NAME, food.name)
            bundle.putString(ARG_DESCRIPTION, food.description)
            bundle.putInt(ARG_IMAGE, food.imageRes)
            fragment.arguments = bundle
            return fragment
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_food_details, container, false)

        val ivFood: ImageView = view.findViewById(R.id.ivFoodDetail)
        val tvName: TextView = view.findViewById(R.id.tvFoodNameDetail)
        val tvDescription: TextView = view.findViewById(R.id.tvFoodDescriptionDetail)

        arguments?.let {
            tvName.text = it.getString(ARG_NAME)
            tvDescription.text = it.getString(ARG_DESCRIPTION)
            ivFood.setImageResource(it.getInt(ARG_IMAGE))
        }

        return view
    }
}
