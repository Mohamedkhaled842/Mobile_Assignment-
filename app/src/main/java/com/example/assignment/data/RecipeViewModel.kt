import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class RecipeViewModel(private val repo: RecipeRepository) : ViewModel() {


    private val _recipes = MutableStateFlow<List<Recipe>>(emptyList())
    val recipes: StateFlow<List<Recipe>> get() = _recipes


    private val _categories = MutableStateFlow<List<String>>(emptyList())
    val categories: StateFlow<List<String>> get() = _categories


    fun loadAllRecipes() {
        viewModelScope.launch {
            _recipes.value = repo.getAll()
            _categories.value = repo.getCategories()
        }
    }


    fun filterRecipes(cat: String) {
        viewModelScope.launch {
            _recipes.value = repo.getByCategory(cat)
        }
    }


    fun insertRecipe(title: String, ingredients: String, category: String) {
        viewModelScope.launch {
            repo.insert(Recipe(title = title, ingredients = ingredients, category = category))
            loadAllRecipes()
        }
    }
}
