package com.example.demo.dao;
import com.example.demo.model.Canho;

import java.util.List;

public interface CanhoDAO {

    // a. Xem danh sách căn hộ
    List<Canho> getAll();

    // b. Xem chi tiết căn hộ
    Canho getById(String id);

    // c. Xem căn hộ theo tòa
    List<Canho> getByMaToa(String maToa);

    // d. Tìm kiếm theo tên
    List<Canho> searchByName(String name);

    // e. Cập nhật căn hộ
    boolean update(Canho canho);
}