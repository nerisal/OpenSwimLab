package com.nerisal.openswimlab.model

data class ImportInfo(
    val sourceHash: String,
    val rawFilePath: String?,
    val importedAt: Long,
)