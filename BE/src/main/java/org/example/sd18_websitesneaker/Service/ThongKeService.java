package org.example.sd18_websitesneaker.Service;


import org.example.sd18_websitesneaker.Dto.DoanhThuThangDTO;
import org.example.sd18_websitesneaker.Dto.SoLuongBanDTO;
import org.example.sd18_websitesneaker.Dto.TopSanPhamDTO;

import java.util.List;
import java.util.Map;

public interface ThongKeService {

    Integer getTongDoanhThu();

    Integer getTongDonHang();

    Integer getTongKhachHang();

    Integer getTongSanPham();

    List<DoanhThuThangDTO> getDoanhThuTheoThang();
    
    List<TopSanPhamDTO> getTopSanPhamBanChay(int top);

    List<Map<String, Object>> getThongKeDonHangTheoTrangThaiHoaDon();
}