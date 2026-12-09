package bai2;

import java.util.ArrayList;
import java.util.List;

public class SinhVienService {
    private final List<SinhVien> list = new ArrayList<>();

    public void them(SinhVien sv) { list.add(sv); }

    public SinhVien sua(SinhVien sv) {
        if (sv == null)
            throw new IllegalArgumentException("Sinh viên không được null");
        if (isBlank(sv.getMaSV()) || isBlank(sv.getTen()) || isBlank(sv.getChuyenNganh()))
            throw new IllegalArgumentException("Các trường không được để trống");
        if (sv.getDiemTrungBinh() < 0 || sv.getDiemTrungBinh() > 10)
            throw new IllegalArgumentException("Điểm phải từ 0 đến 10");

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getMaSV().equals(sv.getMaSV())) {
                list.set(i, sv);
                return sv;
            }
        }
        throw new IllegalArgumentException("Không tìm thấy sinh viên");
    }

    private boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }
}