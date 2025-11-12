import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pdfdoker.model.FileItem
import com.example.pdfdoker.repository.FileRepository
import kotlinx.coroutines.launch

class FileViewModel(private val repo: FileRepository) : ViewModel() {

    private val _files = MutableLiveData<List<FileItem>>()
    val files: LiveData<List<FileItem>> get() = _files

    fun loadFiles(type: String = "all") {
        viewModelScope.launch {
            val list = repo.getFiles(type)
            _files.postValue(list)
        }
    }
}
