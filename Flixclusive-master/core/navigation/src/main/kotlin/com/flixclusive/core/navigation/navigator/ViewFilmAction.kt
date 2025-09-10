package com.flixclusive.core.navigation.navigator

import com.flixclusive.model.film.Film

interface ViewFilmAction {
    fun openFilmScreen(film: Film)
}
