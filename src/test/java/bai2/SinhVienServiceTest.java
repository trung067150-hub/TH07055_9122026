package bai2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SinhVienServiceTest {
    SinhVienService service;

    @BeforeEach
    void setUp() {
        service = new SinhVienService();
        service.them(new SinhVien("SV01", "Nguyen Van A", 20, 7f, 3, "CNTT"));
    }

    private SinhVien svDiem(float diem) {
        return new SinhVien("SV01", "Nguyen Van A", 20, diem, 3, "CNTT");
    }

    // ===== Biên & phân vùng điểm 0-10 =====
    @Test void diem_0()     { assertEquals(0f,   service.sua(svDiem(0f)).getDiemTrungBinh()); }
    @Test void diem_0_1()   { assertEquals(0.1f, service.sua(svDiem(0.1f)).getDiemTrungBinh()); }
    @Test void diem_5()     { assertEquals(5f,   service.sua(svDiem(5f)).getDiemTrungBinh()); }
    @Test void diem_9_9()   { assertEquals(9.9f, service.sua(svDiem(9.9f)).getDiemTrungBinh()); }
    @Test void diem_10()    { assertEquals(10f,  service.sua(svDiem(10f)).getDiemTrungBinh()); }
    @Test void diem_am()    { assertThrows(IllegalArgumentException.class, () -> service.sua(svDiem(-0.1f))); }
    @Test void diem_10_1()  { assertThrows(IllegalArgumentException.class, () -> service.sua(svDiem(10.1f))); }

    // ===== Validate không để trống =====
    @Test void maSV_trong() {
        assertThrows(IllegalArgumentException.class,
                () -> service.sua(new SinhVien("", "A", 20, 7f, 3, "CNTT")));
    }
    @Test void ten_trong() {
        assertThrows(IllegalArgumentException.class,
                () -> service.sua(new SinhVien("SV01", "   ", 20, 7f, 3, "CNTT")));
    }
    @Test void chuyenNganh_null() {
        assertThrows(IllegalArgumentException.class,
                () -> service.sua(new SinhVien("SV01", "A", 20, 7f, 3, null)));
    }

    // ===== Sửa SV không tồn tại =====
    @Test void sua_khongTonTai() {
        assertThrows(IllegalArgumentException.class,
                () -> service.sua(new SinhVien("SV99", "B", 20, 7f, 3, "CNTT")));
    }
}