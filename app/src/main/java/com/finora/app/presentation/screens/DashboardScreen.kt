package com.finora.app.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Savings
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.finora.app.domain.model.Transaction
import com.finora.app.presentation.viewmodel.MainViewModel
import com.finora.app.utils.FormatUtils

@Composable
fun DashboardScreen(
    viewModel: MainViewModel = hiltViewModel(),
    onAddTransactionClick: () -> Unit = {},
    onWalletsClick: () -> Unit = {},
    onBudgetClick: () -> Unit = {},
    onReportsClick: () -> Unit = {}
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val walletNameMap = remember(state.wallets) {
        state.wallets.associate { it.id to it.name }
    }
    var txToDelete by remember { mutableStateOf<Transaction?>(null) }
    var isBalanceVisible by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Kartu saldo ala BRImo: gradien biru, sapaan, saldo + mata, pemasukan/pengeluaran
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(listOf(Color(0xFF00529C), Color(0xFF003D7A))),
                    RoundedCornerShape(bottomStart = 28.dp, bottomEnd = 28.dp)
                )
                .statusBarsPadding()
                .padding(horizontal = 24.dp, vertical = 20.dp)
        ) {
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            "Selamat datang",
                            color = Color.White.copy(alpha = 0.75f),
                            fontSize = 13.sp
                        )
                        Text(
                            "Finora",
                            color = Color.White,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    IconButton(onClick = { isBalanceVisible = !isBalanceVisible }) {
                        Icon(
                            imageVector = if (isBalanceVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                            contentDescription = if (isBalanceVisible) "Sembunyikan saldo" else "Tampilkan saldo",
                            tint = Color.White
                        )
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    "Total Saldo",
                    color = Color.White.copy(alpha = 0.75f),
                    fontSize = 14.sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = if (isBalanceVisible) FormatUtils.formatRupiah(state.totalBalance) else "Rp \u2022\u2022\u2022\u2022\u2022\u2022\u2022\u2022",
                    color = Color.White,
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(20.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .background(Color.White.copy(alpha = 0.12f), RoundedCornerShape(12.dp))
                            .padding(horizontal = 12.dp, vertical = 10.dp)
                    ) {
                        Column {
                            Text("Pemasukan Bulan Ini", color = Color(0xFF86EFAC), fontSize = 12.sp)
                            Text(
                                if (isBalanceVisible) FormatUtils.formatRupiah(state.monthlyIncome) else "Rp \u2022\u2022\u2022\u2022\u2022\u2022",
                                color = Color.White,
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 14.sp
                            )
                        }
                    }
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .background(Color.White.copy(alpha = 0.12f), RoundedCornerShape(12.dp))
                            .padding(horizontal = 12.dp, vertical = 10.dp)
                    ) {
                        Column {
                            Text("Pengeluaran Bulan Ini", color = Color(0xFFFCA5A5), fontSize = 12.sp)
                            Text(
                                if (isBalanceVisible) FormatUtils.formatRupiah(state.monthlyExpense) else "Rp \u2022\u2022\u2022\u2022\u2022\u2022",
                                color = Color.White,
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 14.sp
                            )
                        }
                    }
                }
            }
        }

        // Menu cepat ala BRImo
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 12.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            shape = RoundedCornerShape(16.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                QuickActionItem(
                    label = "Tambah",
                    icon = Icons.Default.Add,
                    onClick = onAddTransactionClick
                )
                QuickActionItem(
                    label = "Dompet",
                    icon = Icons.Default.AccountBalanceWallet,
                    onClick = onWalletsClick
                )
                QuickActionItem(
                    label = "Rencana",
                    icon = Icons.Default.Savings,
                    onClick = onBudgetClick
                )
                QuickActionItem(
                    label = "Laporan",
                    icon = Icons.Default.BarChart,
                    onClick = onReportsClick
                )
            }
        }

        val unpaidBills = state.bills.filter { !it.isPaid }
        if (unpaidBills.isNotEmpty()) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 4.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Text(
                    text = "Ada ${unpaidBills.size} tagihan belum dibayar (Total ${FormatUtils.formatRupiah(unpaidBills.sumOf { it.amount })})",
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "Mutasi Terbaru",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )
            TextButton(onClick = onAddTransactionClick) {
                Text("+ Catat")
            }
        }

        if (state.transactions.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        "Belum ada transaksi",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        "Tekan tombol + di kanan bawah untuk mulai mencatat.",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 8.dp, bottom = 88.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(state.transactions, key = { it.id }) { tx ->
                    val walletLabel = if (tx.type == "transfer") {
                        "${walletNameMap[tx.walletId] ?: "Dompet"} -> ${walletNameMap[tx.toWalletId] ?: "Dompet"}"
                    } else {
                        walletNameMap[tx.walletId] ?: "Dompet"
                    }
                    TransactionItem(
                        tx = tx,
                        walletLabel = walletLabel,
                        onDeleteClick = { txToDelete = tx }
                    )
                }
            }
        }
    }

    txToDelete?.let { tx ->
        AlertDialog(
            onDismissRequest = { txToDelete = null },
            title = { Text("Hapus Transaksi?") },
            text = { Text("Transaksi ${tx.category} sebesar ${FormatUtils.formatRupiah(tx.amount)} akan dihapus.") },
            confirmButton = {
                TextButton(
                    onClick = {
                        viewModel.deleteTransaction(tx)
                        txToDelete = null
                    }
                ) { Text("Hapus", color = MaterialTheme.colorScheme.error) }
            },
            dismissButton = {
                TextButton(onClick = { txToDelete = null }) { Text("Batal") }
            }
        )
    }
}

@Composable
private fun QuickActionItem(
    label: String,
    icon: ImageVector,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier.clickable(onClick = onClick),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(52.dp)
                .background(MaterialTheme.colorScheme.primaryContainer, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(26.dp)
            )
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text(label, fontSize = 12.sp, fontWeight = FontWeight.Medium)
    }
}

@Composable
fun TransactionItem(
    tx: Transaction,
    walletLabel: String,
    onDeleteClick: () -> Unit
) {
    val isIncome = tx.type == "income"
    val isTransfer = tx.type == "transfer"

    val iconBg = when {
        isIncome -> Color(0xFFD1FAE5)
        isTransfer -> Color(0xFFDCE9F5)
        else -> Color(0xFFFEE2E2)
    }
    val iconTint = when {
        isIncome -> Color(0xFF059669)
        isTransfer -> Color(0xFF00529C)
        else -> Color(0xFFEF4444)
    }
    val prefix = when {
        isIncome -> "+"
        isTransfer -> ""
        else -> "-"
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .background(iconBg, RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = when {
                        isIncome -> Icons.Default.ArrowDownward
                        isTransfer -> Icons.Default.SwapHoriz
                        else -> Icons.Default.ArrowUpward
                    },
                    contentDescription = tx.type,
                    tint = iconTint
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    tx.note.ifEmpty { tx.category },
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1
                )
                Text(
                    "${tx.category} \u2022 $walletLabel",
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    FormatUtils.formatDateTime(tx.date),
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = prefix + FormatUtils.formatRupiah(tx.amount),
                    color = iconTint,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )
                IconButton(
                    onClick = onDeleteClick,
                    modifier = Modifier.size(28.dp)
                ) {
                    Icon(
                        Icons.Default.DeleteOutline,
                        contentDescription = "Hapus",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}
