package com.skysoftsolutions.teammanagementsystem.enrollments.viewModel

import androidx.lifecycle.*
import com.skysoftsolutions.teammanagementsystem.enrollments.model.Registration
import com.skysoftsolutions.teammanagementsystem.enrollments.repo.RegistrationRepository
import kotlinx.coroutines.launch

class RegistrationViewModel(
    private val repository: RegistrationRepository = RegistrationRepository()
) : ViewModel() {

    private val _registrations = MutableLiveData<List<Registration>>()
    val registrations: LiveData<List<Registration>> = _registrations

    private val _loading = MutableLiveData<Boolean>()
    val loading: LiveData<Boolean> = _loading

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    fun loadRegistrations() {
        viewModelScope.launch {
            _loading.value = true
            try {
                val list = repository.getRegistrationsOnce()
                _registrations.value = list
            } catch (e: Exception) {
                _error.value = e.message
            } finally {
                _loading.value = false
            }
        }
    }
}
