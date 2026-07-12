package jp.developer.bbee.richuidemo.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenu
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import jp.developer.bbee.richuidemo.component.BackNavigationIcon
import jp.developer.bbee.richuidemo.component.DemoSectionLabel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InputFieldSamplesScreen(onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Input Field Samples") },
                navigationIcon = { BackNavigationIcon(onClick = onBack) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainer,
                ),
            )
        },
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 24.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            item { GroupHeader("IME のバリエーション") }

            item {
                DemoSectionLabel(title = "数字入力", description = "KeyboardType.Number · 数字のみを許可するフィルタ付き")
                NumberInputField(modifier = Modifier.fillMaxWidth())
            }
            item {
                DemoSectionLabel(title = "英数字入力", description = "KeyboardType.Ascii · 半角英数字IME · オートコレクト無効")
                AsciiInputField(modifier = Modifier.fillMaxWidth())
            }
            item {
                DemoSectionLabel(title = "日本語入力（通常）", description = "KeyboardType.Text · 通常の日本語IME")
                JapaneseInputField(modifier = Modifier.fillMaxWidth())
            }
            item {
                DemoSectionLabel(title = "メールアドレス入力", description = "KeyboardType.Email · @ と . が押しやすいIME")
                EmailInputField(modifier = Modifier.fillMaxWidth())
            }
            item {
                DemoSectionLabel(title = "電話番号入力", description = "KeyboardType.Phone · 電話番号向けIME")
                PhoneInputField(modifier = Modifier.fillMaxWidth())
            }
            item {
                DemoSectionLabel(title = "パスワード入力", description = "KeyboardType.Password · 表示/非表示トグル付き")
                PasswordInputField(modifier = Modifier.fillMaxWidth())
            }
            item {
                DemoSectionLabel(title = "小数入力", description = "KeyboardType.Decimal · 金額など小数点を含む数値")
                DecimalInputField(modifier = Modifier.fillMaxWidth())
            }

            item { HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant) }
            item { GroupHeader("入力制限のバリエーション") }

            item {
                DemoSectionLabel(title = "文字数制限", description = "最大文字数を超える入力を拒否 · 入力済み文字数を表示")
                MaxLengthInputField(modifier = Modifier.fillMaxWidth())
            }
            item {
                DemoSectionLabel(title = "行数制限", description = "改行数を最大3行までに制限した複数行入力")
                MaxLinesInputField(modifier = Modifier.fillMaxWidth())
            }
            item {
                DemoSectionLabel(title = "パターンマッチバリデーション", description = "正規表現で郵便番号形式（123-4567）を検証")
                PatternValidationInputField(modifier = Modifier.fillMaxWidth())
            }

            item { HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant) }
            item { GroupHeader("UI（見た目）のバリエーション") }

            item {
                DemoSectionLabel(title = "Outlined / Underlined", description = "枠線タイプと下線タイプ（塗りつぶし）の比較")
                OutlinedVsUnderlinedFields(modifier = Modifier.fillMaxWidth())
            }
            item {
                DemoSectionLabel(title = "Placeholder", description = "未入力時のみ表示されるプレースホルダー文言")
                PlaceholderInputField(modifier = Modifier.fillMaxWidth())
            }
            item {
                DemoSectionLabel(title = "アイコン付き", description = "先頭アイコン + 入力中のみ表示されるクリアボタン")
                IconInputField(modifier = Modifier.fillMaxWidth())
            }

            item { HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant) }
            item { GroupHeader("機能バリエーション") }

            item {
                DemoSectionLabel(title = "タップでフォーカスすると開く", description = "読み取り専用フィールド · タップでメニューを展開")
                TapToOpenSelectorField(modifier = Modifier.fillMaxWidth())
            }
            item {
                DemoSectionLabel(title = "入力候補の予測", description = "入力中の文字列に一致する候補をドロップダウン表示")
                AutocompleteSuggestionField(modifier = Modifier.fillMaxWidth())
            }
            item {
                DemoSectionLabel(title = "過去の入力からの候補（住所）", description = "確定済みの過去入力を履歴として提案")
                AddressHistorySuggestionField(modifier = Modifier.fillMaxWidth())
            }
        }
    }
}

@Composable
private fun GroupHeader(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.primary,
    )
}

// ---------- IME variations ----------

@Composable
private fun NumberInputField(modifier: Modifier = Modifier) {
    var text by remember { mutableStateOf("") }
    OutlinedTextField(
        value = text,
        onValueChange = { candidate -> if (candidate.all { it.isDigit() }) text = candidate },
        label = { Text("数量") },
        placeholder = { Text("0") },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number, imeAction = ImeAction.Next),
        singleLine = true,
        modifier = modifier,
    )
}

@Composable
private fun AsciiInputField(modifier: Modifier = Modifier) {
    val allowedPattern = remember { Regex("^[A-Za-z0-9_]*$") }
    var text by remember { mutableStateOf("") }
    OutlinedTextField(
        value = text,
        onValueChange = { candidate -> if (allowedPattern.matches(candidate)) text = candidate },
        label = { Text("ユーザーID（半角英数字）") },
        placeholder = { Text("taro_1990") },
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Ascii,
            capitalization = KeyboardCapitalization.None,
            autoCorrectEnabled = false,
            imeAction = ImeAction.Next,
        ),
        singleLine = true,
        modifier = modifier,
    )
}

@Composable
private fun JapaneseInputField(modifier: Modifier = Modifier) {
    var text by remember { mutableStateOf("") }
    OutlinedTextField(
        value = text,
        onValueChange = { text = it },
        label = { Text("お名前") },
        placeholder = { Text("山田 太郎") },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text, imeAction = ImeAction.Next),
        singleLine = true,
        modifier = modifier,
    )
}

@Composable
private fun EmailInputField(modifier: Modifier = Modifier) {
    var text by remember { mutableStateOf("") }
    OutlinedTextField(
        value = text,
        onValueChange = { text = it },
        label = { Text("メールアドレス") },
        leadingIcon = { Icon(Icons.Default.Email, contentDescription = null) },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email, imeAction = ImeAction.Next),
        singleLine = true,
        modifier = modifier,
    )
}

@Composable
private fun PhoneInputField(modifier: Modifier = Modifier) {
    var text by remember { mutableStateOf("") }
    OutlinedTextField(
        value = text,
        onValueChange = { text = it },
        label = { Text("電話番号") },
        leadingIcon = { Icon(Icons.Default.Phone, contentDescription = null) },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone, imeAction = ImeAction.Next),
        singleLine = true,
        modifier = modifier,
    )
}

@Composable
private fun PasswordInputField(modifier: Modifier = Modifier) {
    var text by remember { mutableStateOf("") }
    var visible by remember { mutableStateOf(false) }
    OutlinedTextField(
        value = text,
        onValueChange = { text = it },
        label = { Text("パスワード") },
        leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null) },
        trailingIcon = {
            IconButton(onClick = { visible = !visible }) {
                Icon(
                    imageVector = if (visible) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                    contentDescription = if (visible) "非表示にする" else "表示する",
                )
            }
        },
        visualTransformation = if (visible) VisualTransformation.None else PasswordVisualTransformation(),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password, imeAction = ImeAction.Done),
        singleLine = true,
        modifier = modifier,
    )
}

@Composable
private fun DecimalInputField(modifier: Modifier = Modifier) {
    var text by remember { mutableStateOf("") }
    OutlinedTextField(
        value = text,
        onValueChange = { candidate ->
            if (candidate.matches(Regex("^\\d*\\.?\\d*$"))) text = candidate
        },
        label = { Text("金額") },
        leadingIcon = { Text("¥", style = MaterialTheme.typography.titleMedium) },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal, imeAction = ImeAction.Done),
        singleLine = true,
        modifier = modifier,
    )
}

// ---------- Input restriction variations ----------

@Composable
private fun MaxLengthInputField(modifier: Modifier = Modifier) {
    val maxLength = 20
    var text by remember { mutableStateOf("") }
    OutlinedTextField(
        value = text,
        onValueChange = { if (it.length <= maxLength) text = it },
        label = { Text("ニックネーム") },
        supportingText = { Text("${text.length} / $maxLength") },
        singleLine = true,
        modifier = modifier,
    )
}

@Composable
private fun MaxLinesInputField(modifier: Modifier = Modifier) {
    val maxLineCount = 3
    var text by remember { mutableStateOf("") }
    OutlinedTextField(
        value = text,
        onValueChange = { candidate -> if (candidate.count { it == '\n' } < maxLineCount) text = candidate },
        label = { Text("コメント") },
        supportingText = { Text("最大 $maxLineCount 行まで") },
        minLines = maxLineCount,
        maxLines = maxLineCount,
        modifier = modifier,
    )
}

@Composable
private fun PatternValidationInputField(modifier: Modifier = Modifier) {
    val pattern = remember { Regex("^\\d{3}-\\d{4}$") }
    var text by remember { mutableStateOf("") }
    val isValid = text.isEmpty() || pattern.matches(text)
    OutlinedTextField(
        value = text,
        onValueChange = { text = it },
        label = { Text("郵便番号") },
        placeholder = { Text("123-4567") },
        isError = !isValid,
        supportingText = {
            Text(if (isValid) "ハイフン区切りの7桁数字" else "形式が正しくありません: 123-4567")
        },
        singleLine = true,
        modifier = modifier,
    )
}

// ---------- UI variations ----------

@Composable
private fun OutlinedVsUnderlinedFields(modifier: Modifier = Modifier) {
    var outlinedText by remember { mutableStateOf("") }
    var underlinedText by remember { mutableStateOf("") }
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(12.dp)) {
        OutlinedTextField(
            value = outlinedText,
            onValueChange = { outlinedText = it },
            label = { Text("Outlined") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
        )
        TextField(
            value = underlinedText,
            onValueChange = { underlinedText = it },
            label = { Text("Underlined") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
        )
    }
}

@Composable
private fun PlaceholderInputField(modifier: Modifier = Modifier) {
    var text by remember { mutableStateOf("") }
    OutlinedTextField(
        value = text,
        onValueChange = { text = it },
        label = { Text("自己紹介") },
        placeholder = { Text("好きな食べ物やホビーなど自由にどうぞ") },
        singleLine = true,
        modifier = modifier,
    )
}

@Composable
private fun IconInputField(modifier: Modifier = Modifier) {
    var text by remember { mutableStateOf("") }
    OutlinedTextField(
        value = text,
        onValueChange = { text = it },
        label = { Text("検索") },
        leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
        trailingIcon = {
            if (text.isNotEmpty()) {
                IconButton(onClick = { text = "" }) {
                    Icon(Icons.Default.Clear, contentDescription = "クリア")
                }
            }
        },
        singleLine = true,
        modifier = modifier,
    )
}

// ---------- Feature variations ----------

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TapToOpenSelectorField(modifier: Modifier = Modifier) {
    val options = listOf("仕事", "プライベート", "趣味", "その他")
    var expanded by remember { mutableStateOf(false) }
    var selected by remember { mutableStateOf(options.first()) }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = it },
        modifier = modifier,
    ) {
        OutlinedTextField(
            value = selected,
            onValueChange = {},
            readOnly = true,
            label = { Text("カテゴリ") },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            modifier = Modifier
                .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                .fillMaxWidth(),
        )
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
        ) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = { Text(option) },
                    onClick = {
                        selected = option
                        expanded = false
                    },
                )
            }
        }
    }
}

@Composable
private fun AutocompleteSuggestionField(modifier: Modifier = Modifier) {
    val allPrefectures = listOf(
        "東京都", "大阪府", "北海道", "福岡県", "沖縄県", "愛知県", "神奈川県", "埼玉県", "京都府", "広島県",
    )
    var text by remember { mutableStateOf("") }
    var expanded by remember { mutableStateOf(false) }
    val suggestions = remember(text) {
        if (text.isBlank()) emptyList() else allPrefectures.filter { it.contains(text) }
    }

    Column(modifier = modifier) {
        OutlinedTextField(
            value = text,
            onValueChange = {
                text = it
                expanded = true
            },
            label = { Text("都道府県") },
            placeholder = { Text("例: 東京") },
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .onFocusChanged { expanded = it.isFocused && suggestions.isNotEmpty() },
        )
        if (expanded && suggestions.isNotEmpty()) {
            SuggestionDropdownCard(
                items = suggestions,
                onSelect = {
                    text = it
                    expanded = false
                },
            )
        }
    }
}

@Composable
private fun AddressHistorySuggestionField(modifier: Modifier = Modifier) {
    val history = remember {
        mutableStateListOf(
            "東京都渋谷区渋谷1-1-1",
            "大阪府大阪市北区梅田2-2-2",
            "愛知県名古屋市中区栄3-3-3",
        )
    }
    var text by remember { mutableStateOf("") }
    var expanded by remember { mutableStateOf(false) }
    val focusManager = LocalFocusManager.current
    val suggestions = remember(text, history.size) {
        if (text.isBlank()) history.toList() else history.filter { it.contains(text) }
    }

    fun commit() {
        val entry = text.trim()
        text = entry
        if (entry.isNotEmpty() && entry !in history) {
            history.add(0, entry)
        }
        expanded = false
        focusManager.clearFocus()
    }

    Column(modifier = modifier) {
        OutlinedTextField(
            value = text,
            onValueChange = {
                text = it
                expanded = true
            },
            label = { Text("住所") },
            leadingIcon = { Icon(Icons.Default.Home, contentDescription = null) },
            singleLine = true,
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
            keyboardActions = KeyboardActions(onDone = { commit() }),
            modifier = Modifier
                .fillMaxWidth()
                .onFocusChanged { expanded = it.isFocused },
        )
        if (expanded && suggestions.isNotEmpty()) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 4.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh),
            ) {
                Column {
                    suggestions.forEach { suggestion ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    text = suggestion
                                    expanded = false
                                    focusManager.clearFocus()
                                }
                                .padding(horizontal = 12.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Icon(
                                imageVector = Icons.Default.History,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp),
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(suggestion, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SuggestionDropdownCard(items: List<String>, onSelect: (String) -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh),
    ) {
        Column {
            items.forEach { item ->
                Text(
                    text = item,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onSelect(item) }
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                )
            }
        }
    }
}
