package com.example.journalapp.backend

sealed class AuthResult {
    object Success : AuthResult()
    data class Error(val msg: String) : AuthResult()
}
// the end value either can be Success or Error/
// LIke enum but can be attached to data.
// object class is a singleton  ( Only single instance exist )
//