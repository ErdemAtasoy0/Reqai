//Yapay zekanın ana metni analiz edip parçaladığı alt görevleri
// (Örn: "Şifre sıfırlama API'sini yaz") ve bu görevlerin efor puanlarını
// (Story Point) veritabanına yazar. Angular arayüzünde gördüğümüz
// o görevler listesi (Task list), tamamen bu arayüzün veritabanından çektiği
// bilgilerle dolar.
package com.company.reqai.repository;

import com.company.reqai.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
}