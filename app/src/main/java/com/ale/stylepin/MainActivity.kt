package com.ale.stylepin

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.ale.stylepin.core.navigation.NavigationWrapper
import com.ale.stylepin.features.auth.navigation.AuthNavGraph
// Importa HomeNavGraph cuando lo tengas listo
// import com.ale.stylepin.features.home.navigation.HomeNavGraph

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Creamos la lista de grafos que queremos cargar
        val navGraphs = listOf(
            AuthNavGraph()
            // HomeNavGraph() // Agrégalo aquí cuando lo crees
        )

        setContent {
            // Llamamos al Wrapper que configuramos en core
            NavigationWrapper(navGraphs)
        }
    }
}