package com.example.assignment.data

class RecipeRepository(private val dao: RecipeDao) {

    suspend fun insert(recipe: Recipe) = dao.insertRecipe(recipe)

    suspend fun getAll() = dao.getAllRecipes()

    suspend fun getCategories() = dao.getAllCategories()

    suspend fun getByCategory(cat: String) = dao.getRecipesByCategory(cat)
}
