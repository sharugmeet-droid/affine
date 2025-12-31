import java.util.Scanner

object AffineCipher {
    private const val ALPHABET_SIZE = 26

    private fun modInverse(a: Int): Int {
        for (i in 1 until ALPHABET_SIZE) {
            if ((a * i) % ALPHABET_SIZE == 1) return i
        }
        throw IllegalArgumentException("Multiplicative inverse does not exist")
    }

    fun encrypt(text: String, a: Int, b: Int): String {
        return text.uppercase().map {
            if (it in 'A'..'Z') {
                val x = it - 'A'
                ((a * x + b) % ALPHABET_SIZE + 'A'.code).toChar()
            } else it
        }.joinToString("")
    }

    fun decrypt(cipher: String, a: Int, b: Int): String {
        val aInv = modInverse(a)
        return cipher.uppercase().map {
            if (it in 'A'..'Z') {
                val y = it - 'A'
                ((aInv * (y - b + ALPHABET_SIZE)) % ALPHABET_SIZE + 'A'.code).toChar()
            } else it
        }.joinToString("")
    }
}

object RailFenceCipher {

    fun encrypt(text: String, rails: Int): String {
        if (rails <= 1) return text

        val fence = Array(rails) { StringBuilder() }
        var rail = 0
        var direction = 1

        for (char in text) {
            fence[rail].append(char)
            rail += direction
            if (rail == 0 || rail == rails - 1) direction *= -1
        }
        return fence.joinToString("") { it.toString() }
    }

    fun decrypt(cipher: String, rails: Int): String {
        if (rails <= 1) return cipher

        val pattern = IntArray(cipher.length)
        var rail = 0
        var direction = 1

        for (i in cipher.indices) {
            pattern[i] = rail
            rail += direction
            if (rail == 0 || rail == rails - 1) direction *= -1
        }

        val railCounts = IntArray(rails)
        for (p in pattern) railCounts[p]++

        val railsArray = Array(rails) { CharArray(railCounts[it]) }
        var index = 0

        for (r in 0 until rails) {
            for (i in railsArray[r].indices) {
                railsArray[r][i] = cipher[index++]
            }
        }

        val railPositions = IntArray(rails)
        val result = StringBuilder()

        for (p in pattern) {
            result.append(railsArray[p][railPositions[p]++])
        }
        return result.toString()
    }
}

fun main() {
    val scanner = Scanner(System.`in`)

    println("=== Affine Cipher ===")
    print("Enter message: ")
    val message = scanner.nextLine()
    print("Enter key a (coprime with 26): ")
    val a = scanner.nextInt()
    print("Enter key b: ")
    val b = scanner.nextInt()
    scanner.nextLine()

    val affineEncrypted = AffineCipher.encrypt(message, a, b)
    val affineDecrypted = AffineCipher.decrypt(affineEncrypted, a, b)

    println("Encrypted: $affineEncrypted")
    println("Decrypted: $affineDecrypted")

    println("\n=== Rail Fence Cipher ===")
    print("Enter message: ")
    val rfMessage = scanner.nextLine()
    print("Enter number of rails: ")
    val rails = scanner.nextInt()

    val rfEncrypted = RailFenceCipher.encrypt(rfMessage, rails)
    val rfDecrypted = RailFenceCipher.decrypt(rfEncrypted, rails)

    println("Encrypted: $rfEncrypted")
    println("Decrypted: $rfDecrypted")
}
