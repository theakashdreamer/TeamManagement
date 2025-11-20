package com.skysoftsolutions.teammanagementsystem.kidswords

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.skysoftsolutions.teammanagementsystem.R
import com.skysoftsolutions.teammanagementsystem.databinding.ActivityCategoriesBinding
import com.skysoftsolutions.teammanagementsystem.kidsWork.KidsWordsActivity
import com.skysoftsolutions.teammanagementsystem.kidsWork.model.WordCategory



class CategoriesActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCategoriesBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCategoriesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupCards()
    }

    private fun setupCards() {
        // Animals
        binding.cardAnimals.txtCategoryName.text = "Animals"
        binding.cardAnimals.imgCategoryIcon.setImageResource(R.drawable.goal)
        binding.cardAnimals.root.setOnClickListener {
            openKidsWords(WordCategory.ANIMALS)
        }

        // Fruits
        binding.cardFruits.txtCategoryName.text = "Fruits"
        binding.cardFruits.imgCategoryIcon.setImageResource(R.drawable.goal)
        binding.cardFruits.root.setOnClickListener {
            openKidsWords(WordCategory.FRUITS)
        }

        // Colors
        binding.cardColors.txtCategoryName.text = "Colors"
        binding.cardColors.imgCategoryIcon.setImageResource(R.drawable.goal)
        binding.cardColors.root.setOnClickListener {
            openKidsWords(WordCategory.COLORS)
        }

        // Toys
        binding.cardToys.txtCategoryName.text = "Toys"
        binding.cardToys.imgCategoryIcon.setImageResource(R.drawable.goal)
        binding.cardToys.root.setOnClickListener {
            openKidsWords(WordCategory.TOYS)
        }

        // Body Parts
        binding.cardBodyParts.txtCategoryName.text = "Body"
        binding.cardBodyParts.imgCategoryIcon.setImageResource(R.drawable.goal)
        binding.cardBodyParts.root.setOnClickListener {
            openKidsWords(WordCategory.BODY)
        }
    }

    private fun openKidsWords(category: WordCategory) {
        val intent = Intent(this, KidsWordsActivity::class.java)
        intent.putExtra("category", category.name)
        startActivity(intent)
    }
}
