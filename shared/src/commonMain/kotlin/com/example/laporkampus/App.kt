package com.example.laporkampus

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.laporkampus.di.modulAplikasi
import com.example.laporkampus.navigasi.RuteAsisten
import com.example.laporkampus.navigasi.RuteDaftar
import com.example.laporkampus.navigasi.RuteDetail
import com.example.laporkampus.navigasi.RuteForm
import com.example.laporkampus.navigasi.RutePeta
import com.example.laporkampus.navigasi.RuteProfil
import com.example.laporkampus.navigasi.pindahTab
import com.example.laporkampus.ui.FormLaporanScreen
import com.example.laporkampus.ui.LayarAsisten
import com.example.laporkampus.ui.LayarDetail
import com.example.laporkampus.ui.LayarPeta
import com.example.laporkampus.ui.LayarProfil
import com.example.laporkampus.ui.LayarUtama
import org.koin.compose.KoinApplication

private data class TabNavigasi(
    val label: String,
    val simbol: String,
    val rute: Any,
    val cekAktif: (androidx.navigation.NavDestination?) -> Boolean,
)

@Composable
fun App() {
    KoinApplication(application = { modules(modulAplikasi) }) {
        MaterialTheme {
        val navController = rememberNavController()
        val backStackEntry by navController.currentBackStackEntryAsState()
        val tujuanSaatIni = backStackEntry?.destination

        val daftarTab = listOf(
            TabNavigasi("Daftar", "D", RuteDaftar) { it?.hasRoute<RuteDaftar>() == true },
            TabNavigasi("Peta", "M", RutePeta) { it?.hasRoute<RutePeta>() == true },
            TabNavigasi("Asisten", "AI", RuteAsisten) { it?.hasRoute<RuteAsisten>() == true },
            TabNavigasi("Profil", "P", RuteProfil) { it?.hasRoute<RuteProfil>() == true },
        )
        val tampilkanBottomBar = daftarTab.any { it.cekAktif(tujuanSaatIni) }

        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background,
        ) {
            Scaffold(
                bottomBar = {
                    if (tampilkanBottomBar) {
                        NavigationBar {
                            daftarTab.forEach { tab ->
                                val aktif = tab.cekAktif(tujuanSaatIni)
                                NavigationBarItem(
                                    selected = aktif,
                                    onClick = { pindahTab(navController, tab.rute) },
                                    icon = { Text(tab.simbol) },
                                    label = { Text(tab.label) },
                                )
                            }
                        }
                    }
                },
            ) { innerPadding ->
                NavHost(
                    navController = navController,
                    startDestination = RuteDaftar,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                ) {
                    composable<RuteDaftar> {
                        LayarUtama(
                            onTambahLaporan = { navController.navigate(RuteForm) },
                            onPilihLaporan = { laporan ->
                                navController.navigate(RuteDetail(id = laporan.id))
                            },
                        )
                    }
                    composable<RuteDetail> { entry ->
                        val rute = entry.toRoute<RuteDetail>()
                        LayarDetail(
                            id = rute.id,
                            onKembali = { navController.popBackStack() },
                        )
                    }
                    composable<RuteForm> {
                        FormLaporanScreen(
                            onKembali = { navController.popBackStack() },
                            onSelesai = { navController.popBackStack() },
                        )
                    }
                    composable<RutePeta> {
                        LayarPeta(
                            onBukaDetail = { id ->
                                navController.navigate(RuteDetail(id = id))
                            },
                        )
                    }
                    composable<RuteAsisten> {
                        LayarAsisten(
                            onGunakanSaran = { navController.navigate(RuteForm) },
                        )
                    }
                    composable<RuteProfil> {
                        LayarProfil()
                    }
                }
            }
        }
    }
    }
}
