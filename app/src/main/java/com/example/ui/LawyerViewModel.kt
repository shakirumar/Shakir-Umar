package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.AppDatabase
import com.example.data.ConsultationEntity
import com.example.data.LawyerEntity
import com.example.data.LawyerRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@OptIn(ExperimentalCoroutinesApi::class)
class LawyerViewModel(application: Application) : AndroidViewModel(application) {

    private val db = AppDatabase.getDatabase(application)
    private val repository = LawyerRepository(db.lawyerDao())

    // Filter flows
    private val _selectedSpecialty = MutableStateFlow("All")
    val selectedSpecialty = _selectedSpecialty.asStateFlow()

    private val _maxFeeLimit = MutableStateFlow(350.0)
    val maxFeeLimit = _maxFeeLimit.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    // Loaded flow of specialties
    val specialties: StateFlow<List<String>> = repository.specialties
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // Reactively filter lawyers on change of specialty, max fee or query
    val filteredLawyers: StateFlow<List<LawyerEntity>> = combine(
        _selectedSpecialty,
        _maxFeeLimit,
        _searchQuery
    ) { specialty, maxFee, query ->
        Triple(specialty, maxFee, query)
    }.flatMapLatest { (specialty, maxFee, query) ->
        repository.searchLawyers(specialty, maxFee, query)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    // Bookmarked/Saved lawyers list
    val bookmarkedLawyers: StateFlow<List<LawyerEntity>> = repository.bookmarkedLawyers
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // Consultations list
    val allConsultations: StateFlow<List<ConsultationEntity>> = repository.allConsultations
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // Complete unsorted/unfiltered list of all lawyers
    val allLawyers: StateFlow<List<LawyerEntity>> = repository.allLawyers
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun getLawyerById(id: Int): StateFlow<LawyerEntity?> {
        val result = MutableStateFlow<LawyerEntity?>(null)
        viewModelScope.launch {
            repository.getLawyerById(id).collect {
                result.value = it
            }
        }
        return result.asStateFlow()
    }

    // Setters
    fun setSpecialty(specialty: String) {
        _selectedSpecialty.value = specialty
    }

    fun setMaxFee(fee: Double) {
        _maxFeeLimit.value = fee
    }

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    // Actions
    fun toggleSaveLawyer(lawyer: LawyerEntity) {
        viewModelScope.launch {
            repository.toggleBookmark(lawyer.id, lawyer.isSaved)
        }
    }

    fun bookConsultation(
        lawyerId: Int,
        lawyerName: String,
        lawyerSpecialty: String,
        date: String,
        time: String,
        notes: String,
        fee: Double
    ) {
        viewModelScope.launch {
            val appointment = ConsultationEntity(
                lawyerId = lawyerId,
                lawyerName = lawyerName,
                lawyerSpecialty = lawyerSpecialty,
                appointmentDate = date,
                appointmentTime = time,
                notes = notes,
                feePaid = fee,
                status = "Scheduled"
            )
            repository.bookConsultation(appointment)
        }
    }

    fun cancelConsultation(consultationId: Int) {
        viewModelScope.launch {
            repository.cancelConsultation(consultationId)
        }
    }

    fun confirmConsultation(consultationId: Int) {
        viewModelScope.launch {
            repository.confirmConsultation(consultationId)
        }
    }

    // Admin Functions
    fun addLawyer(
        name: String,
        specialty: String,
        fees: Double,
        rating: Double,
        experienceYears: Int,
        location: String,
        bio: String,
        phone: String,
        email: String,
        availableDays: String,
        availableTimes: String
    ) {
        viewModelScope.launch {
            val newLawyer = LawyerEntity(
                name = name,
                specialty = specialty,
                fees = fees,
                rating = if (rating <= 0.0) 4.5 else rating,
                reviewCount = (5..30).random(),
                experienceYears = experienceYears,
                location = location,
                bio = bio,
                phone = phone,
                email = email,
                isVerified = true,
                isSaved = false,
                availableDays = availableDays.ifBlank { "Mon, Tue, Wed" },
                availableTimes = availableTimes.ifBlank { "09:00 AM, 11:30 AM, 02:30 PM" }
            )
            repository.addLawyer(newLawyer)
        }
    }

    fun deleteLawyer(lawyerId: Int) {
        viewModelScope.launch {
            repository.deleteLawyer(lawyerId)
        }
    }

    // Simple Factory Provider to initialize with Application context
    companion object {
        fun provideFactory(application: Application): ViewModelProvider.Factory {
            return object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return LawyerViewModel(application) as T
                }
            }
        }
    }
}
