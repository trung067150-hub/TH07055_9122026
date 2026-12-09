package bai1;

public class TinhTong {
    public int tong(int[] arr) {
        if (arr == null || arr.length == 0)
            throw new IllegalArgumentException("Mảng rỗng");
        int s = 0;
        for (int x : arr) {
            if (x < 1 || x > 1000)
                throw new IllegalArgumentException("Phần tử phải từ 1 đến 1000");
            s += x;
        }
        return s;
    }
}