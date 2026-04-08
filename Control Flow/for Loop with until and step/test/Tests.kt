import org.junit.Assert
import org.junit.Test

class Test {
    @Test fun testSolution() {
        Assert.assertEquals(6, sumEvenNumbers(5)) // 0 + 2 + 4
        Assert.assertEquals(20, sumEvenNumbers(10)) // 0 + 2 + 4 + 6 + 8
    }
}