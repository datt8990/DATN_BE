package org.example.sd18_websitesneaker.repository;

import org.example.sd18_websitesneaker.entity.HoaDon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public interface ThongKeRepository extends JpaRepository<HoaDon , Integer> {

    // Doanh thu theo tháng
    @Query(value = """
            SELECT 
                MONTH(hd.ngay_tao) AS thang, 
                COALESCE(SUM(hd.tong_tien), 0) AS doanh_thu
            FROM hoa_don hd
            WHERE hd.trang_thai_hoa_don = N'Hoàn thành' OR hd.trang_thai_hoa_don = 'COMPLETED'
            GROUP BY MONTH(hd.ngay_tao)
            ORDER BY thang
            """, nativeQuery = true)
    List<Object[]> getDoanhThuTheoThang();

    // Tổng doanh thu (chỉ hóa đơn đã thanh toán)
    @Query(value = """
            SELECT COALESCE(SUM(hd.tong_tien), 0)
            FROM hoa_don hd
            WHERE hd.trang_thai_hoa_don = 'Hoàn thành' or hd.trang_thai_hoa_don = 'COMPLETED'
            """, nativeQuery = true)
    Integer getTongDoanhThu();

    // Tổng đơn hàng
    @Query(value = "SELECT COUNT(*) FROM hoa_don", nativeQuery = true)
    Integer getTongDonHang();

    // Tổng khách hàng
    @Query(value = "SELECT COUNT(*) FROM khach_hang", nativeQuery = true)
    Integer getTongKhachHang();

    // Tổng sản phẩm
    @Query(value = "SELECT COUNT(*) FROM san_pham", nativeQuery = true)
    Integer getTongSanPham();

    // Số lượng bán chạy theo tháng
    @Query(value = """
    SELECT MONTH(hd.ngay_tao) AS thang,
           SUM(hdct.so_luong) AS soLuong
    FROM hoa_don_chi_tiet hdct
    JOIN hoa_don hd ON hdct.id_hoa_don = hd.id
    WHERE hd.trang_thai_hoa_don = 'DA_THANH_TOAN'
    GROUP BY MONTH(hd.ngay_tao)
    ORDER BY thang
    """, nativeQuery = true)
    List<Object[]> getSoLuongBanTheoThang();

    // Số lượng bán chạy theo tuần
    @Query(value = """
    SELECT DATEPART(WEEK, hd.ngay_tao) AS tuan,
           SUM(hdct.so_luong) AS soLuong
    FROM hoa_don_chi_tiet hdct
    JOIN hoa_don hd ON hdct.id_hoa_don = hd.id
    WHERE hd.trang_thai_hoa_don = 'DA_THANH_TOAN'
    GROUP BY DATEPART(WEEK, hd.ngay_tao)
    ORDER BY tuan
    """, nativeQuery = true)
    List<Object[]> getSoLuongBanTheoTuan();

    // Top sản phẩm bán chạy (Top N)
    @Query(value = """
            SELECT TOP (:top) 
                sp.id AS idSanPham,
                sp.ma_san_pham AS maSanPham,
                sp.ten_san_pham AS tenSanPham,
                SUM(hdct.so_luong) AS tongSoLuongBan,
                SUM(hdct.so_luong * hdct.gia) AS tongDoanhThu
            FROM hoa_don_chi_tiet hdct
            JOIN chi_tiet_san_pham ctsp ON hdct.id_ctsp = ctsp.id
            JOIN san_pham sp ON ctsp.id_san_pham = sp.id
            JOIN hoa_don hd ON hdct.id_hoa_don = hd.id
            WHERE hd.trang_thai_hoa_don = N'Hoàn thành' OR hd.trang_thai_hoa_don = 'COMPLETED'
            GROUP BY sp.id, sp.ma_san_pham, sp.ten_san_pham
            ORDER BY tongSoLuongBan DESC
            """, nativeQuery = true)
    List<Object[]> findTopSanPhamBanChay(int top);

    // Trạng thái đơn hàng

    @Query("""
        SELECT new map(hd.trangThaiHoaDon as status, COUNT(hd) as count)
        FROM HoaDon hd
        GROUP BY hd.trangThaiHoaDon
    """)
    List<Map<String, Object>> thongKeDonHangTheoTrangThaiHoaDon();

}
