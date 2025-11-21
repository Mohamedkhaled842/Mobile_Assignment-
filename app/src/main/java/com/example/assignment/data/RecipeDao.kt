import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface RecipeDao {

    @Insert
    suspend fun insertRecipe(recipe: Recipe)

    @Query("SELECT * FROM recipes")
    suspend fun getAllRecipes(): List<Recipe>

    @Query("SELECT DISTINCT category FROM recipes")
    suspend fun getAllCategories(): List<String>

    @Query("SELECT * FROM recipes WHERE category = :cat")
    suspend fun getRecipesByCategory(cat: String): List<Recipe>
}
