package com.example.assignment
import android.os.Bundle
import android.widget.TextView
import androidx.activity.ComponentActivity
import com.example.assignment.R

class RecipeDetailsActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_details)

        val title = intent.getStringExtra("title")
        val category = intent.getStringExtra("category")
        val ingredients = intent.getStringExtra("ingredients")

        findViewById<TextView>(R.id.detailTitle).text = title
        findViewById<TextView>(R.id.detailCategory).text = category
        findViewById<TextView>(R.id.detailIngredients).text = ingredients
    }
}
