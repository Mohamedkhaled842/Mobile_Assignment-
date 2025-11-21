package com.example.assignment

import RecipeViewModel
import RecipeViewModelFactory
import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.activity.ComponentActivity
import androidx.activity.viewModels
import collectIn
import com.example.assignment.data.RecipeRepository


class MainActivity : ComponentActivity() {

    private lateinit var titleInput: EditText
    private lateinit var ingredientsInput: EditText
    private lateinit var categoryInput: EditText
    private lateinit var listView: ListView
    private lateinit var spinner: Spinner

    private val viewModel: RecipeViewModel by viewModels {
        val dao = RecipeDatabase.getDatabase(this).recipeDao()
        RecipeViewModelFactory(RecipeRepository(dao))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        titleInput = findViewById(R.id.titleInput)
        ingredientsInput = findViewById(R.id.ingredientsInput)
        categoryInput = findViewById(R.id.categoryInput)
        listView = findViewById(R.id.recipeList)
        spinner = findViewById(R.id.categorySpinner)

        val saveBtn: Button = findViewById(R.id.saveBtn)
        val filterBtn: Button = findViewById(R.id.filterBtn)
        val showAllBtn: Button = findViewById(R.id.showAllBtn)

        viewModel.loadAllRecipes()


        viewModel.recipes.collectIn(this) { list ->
            val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1,
                list.map { "${it.title} (${it.category})" })
            listView.adapter = adapter

            listView.setOnItemClickListener { _, _, pos, _ ->
                val recipe = list[pos]
                val intent = Intent(this, RecipeDetailsActivity::class.java)
                intent.putExtra("title", recipe.title)
                intent.putExtra("category", recipe.category)
                intent.putExtra("ingredients", recipe.ingredients)
                startActivity(intent)
            }
        }


        viewModel.categories.collectIn(this) { cats ->
            spinner.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, cats)
        }

        saveBtn.setOnClickListener {
            viewModel.insertRecipe(
                titleInput.text.toString(),
                ingredientsInput.text.toString(),
                categoryInput.text.toString()
            )
        }

        filterBtn.setOnClickListener {
            val cat = spinner.selectedItem.toString()
            viewModel.filterRecipes(cat)
        }

        showAllBtn.setOnClickListener {
            viewModel.loadAllRecipes()
        }
    }
}
