//Projede ekstra özellik olarak istenen test kısmını yönetir.
// Yapay zekanın çıkardığı her bir görev için (Task) ürettiği "test senaryolarını"
// (Örn: "Yanlış şifre girildiğinde hata vermeli") ilgili görevle eşleştirerek veritabanına kaydeder ve okur.

package com.company.reqai.repository;

import com.company.reqai.entity.TestScenario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TestScenarioRepository extends JpaRepository<TestScenario, Long> {
}