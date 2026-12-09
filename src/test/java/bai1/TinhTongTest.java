package bai1;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TinhTongTest {
    TinhTong t = new TinhTong();

    // ===== Giá trị biên hợp lệ =====
    @Test void bien_1()      { assertEquals(1, t.tong(new int[]{1})); }
    @Test void bien_2()      { assertEquals(2, t.tong(new int[]{2})); }
    @Test void bien_999()    { assertEquals(999, t.tong(new int[]{999})); }
    @Test void bien_1000()   { assertEquals(1000, t.tong(new int[]{1000})); }

    // ===== Phân vùng hợp lệ =====
    @Test void vungHopLe()   { assertEquals(600, t.tong(new int[]{100, 200, 300})); }

    // ===== Biên + phân vùng không hợp lệ =====
    @Test void bien_0()      { assertThrows(IllegalArgumentException.class, () -> t.tong(new int[]{0})); }
    @Test void bien_1001()   { assertThrows(IllegalArgumentException.class, () -> t.tong(new int[]{1001})); }
    @Test void soAm()        { assertThrows(IllegalArgumentException.class, () -> t.tong(new int[]{-5})); }
    @Test void mangRong()    { assertThrows(IllegalArgumentException.class, () -> t.tong(new int[]{})); }
    @Test void mangNull()    { assertThrows(IllegalArgumentException.class, () -> t.tong(null)); }
}