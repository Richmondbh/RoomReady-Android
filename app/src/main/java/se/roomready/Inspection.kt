package se.roomready

enum class CheckStatus(val label: Int) {
    PASS(R.string.passed),
    FAIL(R.string.failed),
    NOT_CHECKED(R.string.unchecked)
}

data class Inspection(
    val room: Room,
    val checkedAt: Long,
    val display: CheckStatus,
    val sound: CheckStatus,
    val network: CheckStatus
)
