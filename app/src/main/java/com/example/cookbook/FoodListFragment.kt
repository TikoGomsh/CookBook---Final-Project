package com.example.cookbook

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class FoodListFragment : Fragment() {

    private lateinit var rvFood: RecyclerView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val view = inflater.inflate(R.layout.fragment_food_list, container, false)

        rvFood = view.findViewById(R.id.rvFood)
        rvFood.layoutManager = LinearLayoutManager(requireContext())

        val db = AppDatabase.getDatabase(requireContext())
        val dao = db.foodDao()

        lifecycleScope.launch {

            withContext(Dispatchers.IO) {
                if (dao.getAllFoods().isEmpty()) {

                    dao.insertFood(
                        FoodEntity(
                            name = "Pizza",
                            description = "A basic pizza needs dough (flour, yeast, water, salt, olive oil), sauce (tomato-based), cheese (usually mozzarella), and toppings like pepperoni, vegetables (peppers, onions, mushrooms), or meats. You can customize with herbs like oregano and basil, different cheeses (Parmesan, feta), or sauces like BBQ for endless variations. ",
                            imageRes = R.drawable.pizza
                        )
                    )

                    dao.insertFood(
                        FoodEntity(
                            name = "Burger",
                            description = "A burger's core ingredients include a meat patty (usually ground beef), a bun, and toppings like lettuce, tomato, onion, and pickles, along with condiments such as ketchup, mustard, and mayonnaise; however, recipes vary, often adding binders like eggs or breadcrumbs, seasonings like garlic powder, salt, and pepper, and extras like cheese or Worcestershire sauce. ",
                            imageRes = R.drawable.burger
                        )
                    )

                    dao.insertFood(
                        FoodEntity(
                            name = "Sushi",
                            description = "Sushi ingredients center on seasoned short-grain rice, nori (seaweed), and fillings like fresh fish (tuna, salmon) or vegetables (avocado, cucumber), served with soy sauce, wasabi, and pickled ginger (gari) for a complete experience, often using a bamboo mat for rolling. Key components include sushi rice seasoned with rice vinegar, sugar, and salt; fillings such as avocado, cucumber, salmon, tuna, imitation crab; and accompaniments like soy sauce, wasabi, and ginger. ",
                            imageRes = R.drawable.sushi
                        )
                    )

                    dao.insertFood(
                        FoodEntity(
                            name = "Khinkali",
                            description = "Khinkali ingredients primarily include a simple dough (flour, water, salt, sometimes egg) and a juicy meat filling (ground beef/pork/lamb, minced onion, garlic, fresh cilantro, spices like coriander, cumin, pepper, and often broth or water for juiciness). Key flavors come from fresh herbs, garlic, and spices, with the broth-filled interior creating a soup inside the dumpling. ",
                            imageRes = R.drawable.khinkali
                        )
                    )

                    dao.insertFood(
                        FoodEntity(
                            name = "Adjaruli Khachapuri",
                            description = "Adjaruli Khachapuri ingredients include a simple yeasted dough (flour, water/milk, yeast, sugar, salt, oil) and a rich cheese filling, traditionally a mix of Georgian cheeses like Sulguni and Imeruli, often substituted with mozzarella, feta, and sometimes ricotta, topped with a raw egg and butter just before serving to create the iconic boat shape.",
                            imageRes = R.drawable.adjariankhachapuri
                        )
                    )
                }
            }

            val foodList = withContext(Dispatchers.IO) {
                dao.getAllFoods()
            }

            rvFood.adapter = FoodAdapter(foodList) { foodEntity ->
                parentFragmentManager.beginTransaction()
                    .replace(
                        R.id.fragment_container,
                        FoodDetailsFragment.newInstance(foodEntity)
                    )
                    .addToBackStack(null)
                    .commit()
            }
        }

        return view
    }
}
